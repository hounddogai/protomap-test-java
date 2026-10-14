package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive performance obligation policies by code. */
public interface AdaptivePerformanceObligationPolicyStore {
    Optional<AdaptivePerformanceObligationPolicy> find(String code);

    void save(AdaptivePerformanceObligationPolicy item);

    boolean remove(String code);

    List<AdaptivePerformanceObligationPolicy> list();
}
