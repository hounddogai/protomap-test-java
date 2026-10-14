package com.acme.finance.regreport.submission.submissionmetric;

import java.util.List;
import java.util.Optional;

/** Keeps pending submission metrics by code. */
public interface PendingSubmissionMetricStore {
    Optional<PendingSubmissionMetric> find(String code);

    void save(PendingSubmissionMetric item);

    boolean remove(String code);

    List<PendingSubmissionMetric> list();
}
