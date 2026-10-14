package com.acme.finance.revrec.performanceobligation.window;

import java.util.List;
import java.util.Optional;

/** Keeps performance obligation profiles by code. */
public interface PerformanceObligationProfileStore {
    Optional<PerformanceObligationProfile> find(String code);

    void save(PerformanceObligationProfile item);

    boolean remove(String code);

    List<PerformanceObligationProfile> list();
}
