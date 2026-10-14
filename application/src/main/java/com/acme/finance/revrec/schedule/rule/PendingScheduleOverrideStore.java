package com.acme.finance.revrec.schedule.rule;

import java.util.List;
import java.util.Optional;

/** Keeps pending schedule overrides by code. */
public interface PendingScheduleOverrideStore {
    Optional<PendingScheduleOverride> find(String code);

    void save(PendingScheduleOverride item);

    boolean remove(String code);

    List<PendingScheduleOverride> list();
}
