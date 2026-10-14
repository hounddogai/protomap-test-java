package com.acme.finance.revrec.schedule.threshold;

import java.util.List;
import java.util.Optional;

/** Keeps primary schedule preferences by code. */
public interface PrimarySchedulePreferenceStore {
    Optional<PrimarySchedulePreference> find(String code);

    void save(PrimarySchedulePreference item);

    boolean remove(String code);

    List<PrimarySchedulePreference> list();
}
