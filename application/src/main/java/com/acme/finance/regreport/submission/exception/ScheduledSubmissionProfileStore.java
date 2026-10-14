package com.acme.finance.regreport.submission.exception;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled submission profiles by code. */
public interface ScheduledSubmissionProfileStore {
    Optional<ScheduledSubmissionProfile> find(String code);

    void save(ScheduledSubmissionProfile item);

    boolean remove(String code);

    List<ScheduledSubmissionProfile> list();
}
