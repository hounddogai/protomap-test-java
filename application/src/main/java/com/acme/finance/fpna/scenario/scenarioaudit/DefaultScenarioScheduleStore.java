package com.acme.finance.fpna.scenario.scenarioaudit;

import java.util.List;
import java.util.Optional;

/** Keeps default scenario schedules by code. */
public interface DefaultScenarioScheduleStore {
    Optional<DefaultScenarioSchedule> find(String code);

    void save(DefaultScenarioSchedule item);

    boolean remove(String code);

    List<DefaultScenarioSchedule> list();
}
