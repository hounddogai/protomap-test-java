package com.acme.finance.revrec.performanceobligation.segment;

import java.util.List;
import java.util.Optional;

/** Keeps performance obligation bundles by code. */
public interface PerformanceObligationBundleStore {
    Optional<PerformanceObligationBundle> find(String code);

    void save(PerformanceObligationBundle item);

    boolean remove(String code);

    List<PerformanceObligationBundle> list();
}
