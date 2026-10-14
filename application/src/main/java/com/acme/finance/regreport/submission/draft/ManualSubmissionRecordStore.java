package com.acme.finance.regreport.submission.draft;

import java.util.List;
import java.util.Optional;

/** Keeps manual submission records by code. */
public interface ManualSubmissionRecordStore {
    Optional<ManualSubmissionRecord> find(String code);

    void save(ManualSubmissionRecord item);

    boolean remove(String code);

    List<ManualSubmissionRecord> list();
}
