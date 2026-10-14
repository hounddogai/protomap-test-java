package com.acme.finance.revrec.schedule.claim;

import java.util.List;
import java.util.Optional;

/** Keeps regional schedule items by code. */
public interface RegionalScheduleItemStore {
    Optional<RegionalScheduleItem> find(String code);

    void save(RegionalScheduleItem item);

    boolean remove(String code);

    List<RegionalScheduleItem> list();
}
