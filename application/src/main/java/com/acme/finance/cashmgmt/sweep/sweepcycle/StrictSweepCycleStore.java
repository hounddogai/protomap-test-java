package com.acme.finance.cashmgmt.sweep.sweepcycle;

import java.util.List;
import java.util.Optional;

/** Keeps strict sweep cycles by code. */
public interface StrictSweepCycleStore {
    Optional<StrictSweepCycle> find(String code);

    void save(StrictSweepCycle item);

    boolean remove(String code);

    List<StrictSweepCycle> list();
}
