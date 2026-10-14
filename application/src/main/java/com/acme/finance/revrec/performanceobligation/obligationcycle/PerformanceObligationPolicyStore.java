package com.acme.finance.revrec.performanceobligation.obligationcycle;

import java.util.List;
import java.util.Optional;

/** Keeps performance obligation policies by code. */
public interface PerformanceObligationPolicyStore {
    Optional<PerformanceObligationPolicy> find(String code);

    void save(PerformanceObligationPolicy item);

    boolean remove(String code);

    List<PerformanceObligationPolicy> list();
}
