package com.acme.finance.fpna.scenario.template;

import java.util.List;
import java.util.Optional;

/** Keeps scenario schedules by code. */
public interface ScenarioScheduleStore {
    Optional<ScenarioSchedule> find(String code);

    void save(ScenarioSchedule item);

    boolean remove(String code);

    List<ScenarioSchedule> list();
}
