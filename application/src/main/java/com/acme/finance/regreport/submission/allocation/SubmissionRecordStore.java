package com.acme.finance.regreport.submission.allocation;

import java.util.List;
import java.util.Optional;

/** Keeps submission records by code. */
public interface SubmissionRecordStore {
    Optional<SubmissionRecord> find(String code);

    void save(SubmissionRecord item);

    boolean remove(String code);

    List<SubmissionRecord> list();
}
