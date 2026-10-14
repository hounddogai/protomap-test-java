package com.acme.finance.regreport.submission.exception;

import java.util.List;
import java.util.Optional;

/** Keeps submission segments by code. */
public interface SubmissionSegmentStore {
    Optional<SubmissionSegment> find(String code);

    void save(SubmissionSegment item);

    boolean remove(String code);

    List<SubmissionSegment> list();
}
