package com.acme.finance.revrec.performanceobligation.preference;

import java.util.List;
import java.util.Optional;

/** Keeps performance obligation preferences by code. */
public interface PerformanceObligationPreferenceStore {
    Optional<PerformanceObligationPreference> find(String code);

    void save(PerformanceObligationPreference item);

    boolean remove(String code);

    List<PerformanceObligationPreference> list();
}
