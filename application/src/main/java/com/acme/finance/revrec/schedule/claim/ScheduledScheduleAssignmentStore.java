package com.acme.finance.revrec.schedule.claim;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled schedule assignments by code. */
public interface ScheduledScheduleAssignmentStore {
    Optional<ScheduledScheduleAssignment> find(String code);

    void save(ScheduledScheduleAssignment item);

    boolean remove(String code);

    List<ScheduledScheduleAssignment> list();
}
