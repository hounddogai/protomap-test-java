package com.acme.finance.revrec.schedule.group;

import java.util.List;
import java.util.Optional;

/** Keeps schedule bundles by code. */
public interface ScheduleBundleStore {
    Optional<ScheduleBundle> find(String code);

    void save(ScheduleBundle item);

    boolean remove(String code);

    List<ScheduleBundle> list();
}
