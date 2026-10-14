package com.acme.finance.regreport.submission.metric;

import java.util.List;
import java.util.Optional;

/** Keeps submission metrics by code. */
public interface SubmissionMetricStore {
    Optional<SubmissionMetric> find(String code);

    void save(SubmissionMetric item);

    boolean remove(String code);

    List<SubmissionMetric> list();
}
