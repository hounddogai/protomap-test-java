package com.acme.finance.revrec.schedule.group;

import java.util.List;
import java.util.Optional;

/** Keeps schedule scores by code. */
public interface ScheduleScoreStore {
    Optional<ScheduleScore> find(String code);

    void save(ScheduleScore item);

    boolean remove(String code);

    List<ScheduleScore> list();
}
