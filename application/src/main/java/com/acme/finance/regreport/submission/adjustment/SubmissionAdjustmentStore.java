package com.acme.finance.regreport.submission.adjustment;

import java.util.List;
import java.util.Optional;

/** Keeps submission adjustments by code. */
public interface SubmissionAdjustmentStore {
    Optional<SubmissionAdjustment> find(String code);

    void save(SubmissionAdjustment item);

    boolean remove(String code);

    List<SubmissionAdjustment> list();
}
