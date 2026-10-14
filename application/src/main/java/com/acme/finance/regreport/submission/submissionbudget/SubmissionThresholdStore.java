package com.acme.finance.regreport.submission.submissionbudget;

import java.util.List;
import java.util.Optional;

/** Keeps submission thresholds by code. */
public interface SubmissionThresholdStore {
    Optional<SubmissionThreshold> find(String code);

    void save(SubmissionThreshold item);

    boolean remove(String code);

    List<SubmissionThreshold> list();
}
