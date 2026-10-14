package com.acme.finance.cashmgmt.sweep.notice;

import java.util.List;
import java.util.Optional;

/** Keeps sweep slots by code. */
public interface SweepSlotStore {
    Optional<SweepSlot> find(String code);

    void save(SweepSlot item);

    boolean remove(String code);

    List<SweepSlot> list();
}
