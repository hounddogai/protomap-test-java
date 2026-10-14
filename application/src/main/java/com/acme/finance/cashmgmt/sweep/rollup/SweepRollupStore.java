package com.acme.finance.cashmgmt.sweep.rollup;

import java.util.List;
import java.util.Optional;

/** Keeps sweep rollups by code. */
public interface SweepRollupStore {
    Optional<SweepRollup> find(String code);

    void save(SweepRollup item);

    boolean remove(String code);

    List<SweepRollup> list();
}
