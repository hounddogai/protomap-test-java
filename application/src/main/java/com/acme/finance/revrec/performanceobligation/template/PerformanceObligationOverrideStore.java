package com.acme.finance.revrec.performanceobligation.template;

import java.util.List;
import java.util.Optional;

/** Keeps performance obligation overrides by code. */
public interface PerformanceObligationOverrideStore {
    Optional<PerformanceObligationOverride> find(String code);

    void save(PerformanceObligationOverride item);

    boolean remove(String code);

    List<PerformanceObligationOverride> list();
}
