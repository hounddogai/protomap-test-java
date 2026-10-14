package com.acme.finance.investor.commitment.milestone;

import java.util.List;
import java.util.Optional;

/** Keeps commitment metrics by code. */
public interface CommitmentMetricStore {
    Optional<CommitmentMetric> find(String code);

    void save(CommitmentMetric item);

    boolean remove(String code);

    List<CommitmentMetric> list();
}
