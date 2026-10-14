package com.acme.finance.revrec.performanceobligation.obligationcycle;

import java.util.List;
import java.util.Optional;

/** Keeps lenient performance obligation profiles by code. */
public interface LenientPerformanceObligationProfileStore {
    Optional<LenientPerformanceObligationProfile> find(String code);

    void save(LenientPerformanceObligationProfile item);

    boolean remove(String code);

    List<LenientPerformanceObligationProfile> list();
}
