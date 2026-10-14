package com.acme.finance.revrec.schedule.slot;

import java.util.List;
import java.util.Optional;

/** Keeps strict schedule slots by code. */
public interface StrictScheduleSlotStore {
    Optional<StrictScheduleSlot> find(String code);

    void save(StrictScheduleSlot item);

    boolean remove(String code);

    List<StrictScheduleSlot> list();
}
