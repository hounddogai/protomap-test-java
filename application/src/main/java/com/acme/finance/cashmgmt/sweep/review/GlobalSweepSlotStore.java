package com.acme.finance.cashmgmt.sweep.review;

import java.util.List;
import java.util.Optional;

/** Keeps global sweep slots by code. */
public interface GlobalSweepSlotStore {
    Optional<GlobalSweepSlot> find(String code);

    void save(GlobalSweepSlot item);

    boolean remove(String code);

    List<GlobalSweepSlot> list();
}
