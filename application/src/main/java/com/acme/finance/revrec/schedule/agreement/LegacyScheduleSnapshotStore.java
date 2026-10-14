package com.acme.finance.revrec.schedule.agreement;

import java.util.List;
import java.util.Optional;

/** Keeps legacy schedule snapshots by code. */
public interface LegacyScheduleSnapshotStore {
    Optional<LegacyScheduleSnapshot> find(String code);

    void save(LegacyScheduleSnapshot item);

    boolean remove(String code);

    List<LegacyScheduleSnapshot> list();
}
