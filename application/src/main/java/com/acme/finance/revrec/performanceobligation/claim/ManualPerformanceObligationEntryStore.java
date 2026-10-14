package com.acme.finance.revrec.performanceobligation.claim;

import java.util.List;
import java.util.Optional;

/** Keeps manual performance obligation entries by code. */
public interface ManualPerformanceObligationEntryStore {
    Optional<ManualPerformanceObligationEntry> find(String code);

    void save(ManualPerformanceObligationEntry item);

    boolean remove(String code);

    List<ManualPerformanceObligationEntry> list();
}
