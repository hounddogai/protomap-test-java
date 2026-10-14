package com.acme.finance.revrec.schedule.agreement;

import java.util.List;
import java.util.Optional;

/** Keeps schedule snapshots by code. */
public interface ScheduleSnapshotStore {
    Optional<ScheduleSnapshot> find(String code);

    void save(ScheduleSnapshot item);

    boolean remove(String code);

    List<ScheduleSnapshot> list();
}
