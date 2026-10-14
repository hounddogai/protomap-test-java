package com.acme.finance.revrec.performanceobligation.obligationcycle;

import java.util.List;
import java.util.Optional;

/** Keeps legacy performance obligation preferences by code. */
public interface LegacyPerformanceObligationPreferenceStore {
    Optional<LegacyPerformanceObligationPreference> find(String code);

    void save(LegacyPerformanceObligationPreference item);

    boolean remove(String code);

    List<LegacyPerformanceObligationPreference> list();
}
