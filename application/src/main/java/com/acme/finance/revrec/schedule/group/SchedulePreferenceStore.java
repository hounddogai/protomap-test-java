package com.acme.finance.revrec.schedule.group;

import java.util.List;
import java.util.Optional;

/** Keeps schedule preferences by code. */
public interface SchedulePreferenceStore {
    Optional<SchedulePreference> find(String code);

    void save(SchedulePreference item);

    boolean remove(String code);

    List<SchedulePreference> list();
}
