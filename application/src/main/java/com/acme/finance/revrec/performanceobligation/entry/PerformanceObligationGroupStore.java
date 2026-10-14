package com.acme.finance.revrec.performanceobligation.entry;

import java.util.List;
import java.util.Optional;

/** Keeps performance obligation groups by code. */
public interface PerformanceObligationGroupStore {
    Optional<PerformanceObligationGroup> find(String code);

    void save(PerformanceObligationGroup item);

    boolean remove(String code);

    List<PerformanceObligationGroup> list();
}
