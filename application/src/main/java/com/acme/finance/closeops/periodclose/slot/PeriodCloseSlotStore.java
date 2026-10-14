package com.acme.finance.closeops.periodclose.slot;

import java.util.List;
import java.util.Optional;

/** Keeps period close slots by code. */
public interface PeriodCloseSlotStore {
    Optional<PeriodCloseSlot> find(String code);

    void save(PeriodCloseSlot item);

    boolean remove(String code);

    List<PeriodCloseSlot> list();
}
