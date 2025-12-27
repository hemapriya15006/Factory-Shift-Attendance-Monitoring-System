package com.examly.springapp.service;

import com.examly.springapp.model.DailyAttendanceSummary;
import com.examly.springapp.repository.DailyAttendanceSummaryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class DailyAttendanceSummaryService {

    @Autowired
    private DailyAttendanceSummaryRepository repository;

    public DailyAttendanceSummary createSummary(DailyAttendanceSummary summary) {
        return repository.save(summary);
    }

    public Page<DailyAttendanceSummary> getByEmployeeId(Long employeeId, Pageable pageable) {
        return repository.findByEmployeeId(employeeId, pageable);
    }

    public Page<DailyAttendanceSummary> getByEmployeeCode(
            String employeeCode,
            LocalDate startDate,
            LocalDate endDate,
            Pageable pageable) {
        return repository.findByEmployeeCodeAndDateBetween(employeeCode, startDate, endDate, pageable);
    }
}