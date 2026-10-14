package com.acme.finance.regreport.submission.submissionadjustment;

import java.util.List;
import java.util.Optional;

/** Keeps strict submission adjustments by code. */
public interface StrictSubmissionAdjustmentStore {
    Optional<StrictSubmissionAdjustment> find(String code);

    void save(StrictSubmissionAdjustment item);

    boolean remove(String code);

    List<StrictSubmissionAdjustment> list();
}
