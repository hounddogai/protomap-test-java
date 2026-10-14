package com.acme.finance.fpna.scenario.schedule;

import java.util.List;
import java.util.Optional;

/** Keeps legacy scenario schedules by code. */
public interface LegacyScenarioScheduleStore {
    Optional<LegacyScenarioSchedule> find(String code);

    void save(LegacyScenarioSchedule item);

    boolean remove(String code);

    List<LegacyScenarioSchedule> list();
}
