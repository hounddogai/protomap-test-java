package com.acme.finance.regreport.submission.submissionmetric;

import java.util.List;
import java.util.Optional;

/** Keeps submission baselines by code. */
public interface SubmissionBaselineStore {
    Optional<SubmissionBaseline> find(String code);

    void save(SubmissionBaseline item);

    boolean remove(String code);

    List<SubmissionBaseline> list();
}
