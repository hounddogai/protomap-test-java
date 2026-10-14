package com.acme.finance.revrec.performanceobligation.milestone;

import java.util.List;
import java.util.Optional;

/** Keeps performance obligation snapshots by code. */
public interface PerformanceObligationSnapshotStore {
    Optional<PerformanceObligationSnapshot> find(String code);

    void save(PerformanceObligationSnapshot item);

    boolean remove(String code);

    List<PerformanceObligationSnapshot> list();
}
