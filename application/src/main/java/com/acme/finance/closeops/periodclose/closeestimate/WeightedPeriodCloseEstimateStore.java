package com.acme.finance.closeops.periodclose.closeestimate;

import java.util.List;
import java.util.Optional;

/** Keeps weighted period close estimates by code. */
public interface WeightedPeriodCloseEstimateStore {
    Optional<WeightedPeriodCloseEstimate> find(String code);

    void save(WeightedPeriodCloseEstimate item);

    boolean remove(String code);

    List<WeightedPeriodCloseEstimate> list();
}
