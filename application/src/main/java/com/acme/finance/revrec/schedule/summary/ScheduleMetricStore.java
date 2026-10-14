package com.acme.finance.revrec.schedule.summary;

import java.util.List;
import java.util.Optional;

/** Keeps schedule metrics by code. */
public interface ScheduleMetricStore {
    Optional<ScheduleMetric> find(String code);

    void save(ScheduleMetric item);

    boolean remove(String code);

    List<ScheduleMetric> list();
}
