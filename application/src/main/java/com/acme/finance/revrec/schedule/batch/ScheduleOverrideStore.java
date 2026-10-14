package com.acme.finance.revrec.schedule.batch;

import java.util.List;
import java.util.Optional;

/** Keeps schedule overrides by code. */
public interface ScheduleOverrideStore {
    Optional<ScheduleOverride> find(String code);

    void save(ScheduleOverride item);

    boolean remove(String code);

    List<ScheduleOverride> list();
}
