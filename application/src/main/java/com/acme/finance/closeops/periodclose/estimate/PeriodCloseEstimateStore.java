package com.acme.finance.closeops.periodclose.estimate;

import java.util.List;
import java.util.Optional;

/** Keeps period close estimates by code. */
public interface PeriodCloseEstimateStore {
    Optional<PeriodCloseEstimate> find(String code);

    void save(PeriodCloseEstimate item);

    boolean remove(String code);

    List<PeriodCloseEstimate> list();
}
