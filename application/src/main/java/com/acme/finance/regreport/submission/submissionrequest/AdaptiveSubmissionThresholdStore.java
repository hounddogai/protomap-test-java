package com.acme.finance.regreport.submission.submissionrequest;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive submission thresholds by code. */
public interface AdaptiveSubmissionThresholdStore {
    Optional<AdaptiveSubmissionThreshold> find(String code);

    void save(AdaptiveSubmissionThreshold item);

    boolean remove(String code);

    List<AdaptiveSubmissionThreshold> list();
}
