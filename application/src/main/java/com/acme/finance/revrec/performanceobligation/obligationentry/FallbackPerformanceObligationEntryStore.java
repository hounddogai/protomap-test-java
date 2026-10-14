package com.acme.finance.revrec.performanceobligation.obligationentry;

import java.util.List;
import java.util.Optional;

/** Keeps fallback performance obligation entries by code. */
public interface FallbackPerformanceObligationEntryStore {
    Optional<FallbackPerformanceObligationEntry> find(String code);

    void save(FallbackPerformanceObligationEntry item);

    boolean remove(String code);

    List<FallbackPerformanceObligationEntry> list();
}
