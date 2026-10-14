package com.acme.finance.closeops.periodclose.budget;

import java.util.List;
import java.util.Optional;

/** Keeps period close schedules by code. */
public interface PeriodCloseScheduleStore {
    Optional<PeriodCloseSchedule> find(String code);

    void save(PeriodCloseSchedule item);

    boolean remove(String code);

    List<PeriodCloseSchedule> list();
}
