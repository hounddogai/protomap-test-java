package com.acme.finance.revrec.performanceobligation.ledger;

import java.util.List;
import java.util.Optional;

/** Keeps performance obligation adjustments by code. */
public interface PerformanceObligationAdjustmentStore {
    Optional<PerformanceObligationAdjustment> find(String code);

    void save(PerformanceObligationAdjustment item);

    boolean remove(String code);

    List<PerformanceObligationAdjustment> list();
}
