package com.acme.finance.regreport.submission.reservation;

import java.util.List;
import java.util.Optional;

/** Keeps submission schedules by code. */
public interface SubmissionScheduleStore {
    Optional<SubmissionSchedule> find(String code);

    void save(SubmissionSchedule item);

    boolean remove(String code);

    List<SubmissionSchedule> list();
}
