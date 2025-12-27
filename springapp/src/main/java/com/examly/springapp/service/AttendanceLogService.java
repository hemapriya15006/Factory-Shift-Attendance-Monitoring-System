package com.examly.springapp.service;

import com.examly.springapp.model.AttendanceLog;
import java.util.List;

public interface AttendanceLogService {
    AttendanceLog saveAttendanceLog(AttendanceLog attendanceLog);
    AttendanceLog getAttendanceLogById(Long id);
    AttendanceLog updateAttendanceLog(Long id, AttendanceLog attendanceLog);
    List<AttendanceLog> getAllAttendanceLogs();
}
