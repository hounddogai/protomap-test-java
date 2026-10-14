package com.acme.finance.revrec.performanceobligation.claim;

import java.util.List;
import java.util.Optional;

/** Keeps performance obligation claims by code. */
public interface PerformanceObligationClaimStore {
    Optional<PerformanceObligationClaim> find(String code);

    void save(PerformanceObligationClaim item);

    boolean remove(String code);

    List<PerformanceObligationClaim> list();
}
