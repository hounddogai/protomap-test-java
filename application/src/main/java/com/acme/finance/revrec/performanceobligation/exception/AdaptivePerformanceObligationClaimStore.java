package com.acme.finance.revrec.performanceobligation.exception;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive performance obligation claims by code. */
public interface AdaptivePerformanceObligationClaimStore {
    Optional<AdaptivePerformanceObligationClaim> find(String code);

    void save(AdaptivePerformanceObligationClaim item);

    boolean remove(String code);

    List<AdaptivePerformanceObligationClaim> list();
}
