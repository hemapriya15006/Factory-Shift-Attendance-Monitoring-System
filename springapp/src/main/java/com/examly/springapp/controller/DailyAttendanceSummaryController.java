package com.examly.springapp.controller;

import com.examly.springapp.model.DailyAttendanceSummary;
import com.examly.springapp.service.DailyAttendanceSummaryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/daily-summary")
public class DailyAttendanceSummaryController {

    @Autowired
    private DailyAttendanceSummaryService service;

    @PostMapping("/create")
    public DailyAttendanceSummary createSummary(@RequestBody DailyAttendanceSummary summary) {
        return service.createSummary(summary);
    }

    @GetMapping("/employee/{employeeId}")
    public Page<DailyAttendanceSummary> getByEmployeeId(
            @PathVariable Long employeeId,
            Pageable pageable) {
        return service.getByEmployeeId(employeeId, pageable);
    }

    @GetMapping("/employee/code/{employeeCode}")
    public Page<DailyAttendanceSummary> getByEmployeeCode(
            @PathVariable String employeeCode,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
                    LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
                    LocalDate endDate,
            Pageable pageable) {
        return service.getByEmployeeCode(
                employeeCode, startDate, endDate, pageable);
    }
}

