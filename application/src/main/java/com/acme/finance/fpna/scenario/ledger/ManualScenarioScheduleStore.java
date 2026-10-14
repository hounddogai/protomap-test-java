package com.acme.finance.fpna.scenario.ledger;

import java.util.List;
import java.util.Optional;

/** Keeps manual scenario schedules by code. */
public interface ManualScenarioScheduleStore {
    Optional<ManualScenarioSchedule> find(String code);

    void save(ManualScenarioSchedule item);

    boolean remove(String code);

    List<ManualScenarioSchedule> list();
}
