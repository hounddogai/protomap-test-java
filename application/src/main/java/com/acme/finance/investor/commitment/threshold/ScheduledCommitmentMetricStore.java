package com.acme.finance.investor.commitment.threshold;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled commitment metrics by code. */
public interface ScheduledCommitmentMetricStore {
    Optional<ScheduledCommitmentMetric> find(String code);

    void save(ScheduledCommitmentMetric item);

    boolean remove(String code);

    List<ScheduledCommitmentMetric> list();
}
