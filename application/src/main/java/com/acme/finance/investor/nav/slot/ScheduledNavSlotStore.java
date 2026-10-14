package com.acme.finance.investor.nav.slot;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled nav slots by code. */
public interface ScheduledNavSlotStore {
    Optional<ScheduledNavSlot> find(String code);

    void save(ScheduledNavSlot item);

    boolean remove(String code);

    List<ScheduledNavSlot> list();
}
