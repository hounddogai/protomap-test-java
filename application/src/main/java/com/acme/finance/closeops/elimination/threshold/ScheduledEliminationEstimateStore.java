package com.acme.finance.closeops.elimination.threshold;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled elimination estimates by code. */
public interface ScheduledEliminationEstimateStore {
    Optional<ScheduledEliminationEstimate> find(String code);

    void save(ScheduledEliminationEstimate item);

    boolean remove(String code);

    List<ScheduledEliminationEstimate> list();
}
