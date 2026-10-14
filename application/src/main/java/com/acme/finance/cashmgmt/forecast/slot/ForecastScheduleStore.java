package com.acme.finance.cashmgmt.forecast.slot;

import java.util.List;
import java.util.Optional;

/** Keeps forecast schedules by code. */
public interface ForecastScheduleStore {
    Optional<ForecastSchedule> find(String code);

    void save(ForecastSchedule item);

    boolean remove(String code);

    List<ForecastSchedule> list();
}
