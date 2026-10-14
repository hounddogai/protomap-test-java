package com.acme.finance.cashmgmt.sweep.cycle;

import java.util.List;
import java.util.Optional;

/** Keeps tiered sweep cycles by code. */
public interface TieredSweepCycleStore {
    Optional<TieredSweepCycle> find(String code);

    void save(TieredSweepCycle item);

    boolean remove(String code);

    List<TieredSweepCycle> list();
}
