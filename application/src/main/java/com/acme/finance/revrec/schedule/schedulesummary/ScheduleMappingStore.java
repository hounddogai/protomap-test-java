package com.acme.finance.revrec.schedule.schedulesummary;

import java.util.List;
import java.util.Optional;

/** Keeps schedule mappings by code. */
public interface ScheduleMappingStore {
    Optional<ScheduleMapping> find(String code);

    void save(ScheduleMapping item);

    boolean remove(String code);

    List<ScheduleMapping> list();
}
