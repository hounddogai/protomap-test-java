package com.acme.finance.revrec.performanceobligation.claim;

import java.util.List;
import java.util.Optional;

/** Keeps fallback performance obligation claims by code. */
public interface FallbackPerformanceObligationClaimStore {
    Optional<FallbackPerformanceObligationClaim> find(String code);

    void save(FallbackPerformanceObligationClaim item);

    boolean remove(String code);

    List<FallbackPerformanceObligationClaim> list();
}
