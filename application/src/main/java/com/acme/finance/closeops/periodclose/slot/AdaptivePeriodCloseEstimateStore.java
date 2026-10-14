package com.acme.finance.closeops.periodclose.slot;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive period close estimates by code. */
public interface AdaptivePeriodCloseEstimateStore {
    Optional<AdaptivePeriodCloseEstimate> find(String code);

    void save(AdaptivePeriodCloseEstimate item);

    boolean remove(String code);

    List<AdaptivePeriodCloseEstimate> list();
}
