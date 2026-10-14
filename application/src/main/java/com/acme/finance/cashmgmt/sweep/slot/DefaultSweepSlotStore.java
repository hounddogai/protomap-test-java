package com.acme.finance.cashmgmt.sweep.slot;

import java.util.List;
import java.util.Optional;

/** Keeps default sweep slots by code. */
public interface DefaultSweepSlotStore {
    Optional<DefaultSweepSlot> find(String code);

    void save(DefaultSweepSlot item);

    boolean remove(String code);

    List<DefaultSweepSlot> list();
}
