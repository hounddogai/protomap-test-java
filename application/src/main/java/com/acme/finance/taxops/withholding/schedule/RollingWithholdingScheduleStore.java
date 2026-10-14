package com.acme.finance.taxops.withholding.schedule;

import java.util.List;
import java.util.Optional;

/** Keeps rolling withholding schedules by code. */
public interface RollingWithholdingScheduleStore {
    Optional<RollingWithholdingSchedule> find(String code);

    void save(RollingWithholdingSchedule item);

    boolean remove(String code);

    List<RollingWithholdingSchedule> list();
}
