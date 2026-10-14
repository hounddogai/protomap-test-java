package com.acme.finance.revrec.schedule.group;

import java.util.List;
import java.util.Optional;

/** Keeps schedule groups by code. */
public interface ScheduleGroupStore {
    Optional<ScheduleGroup> find(String code);

    void save(ScheduleGroup item);

    boolean remove(String code);

    List<ScheduleGroup> list();
}
