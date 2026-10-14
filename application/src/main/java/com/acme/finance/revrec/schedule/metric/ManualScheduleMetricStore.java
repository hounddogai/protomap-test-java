package com.acme.finance.revrec.schedule.metric;

import java.util.List;
import java.util.Optional;

/** Keeps manual schedule metrics by code. */
public interface ManualScheduleMetricStore {
    Optional<ManualScheduleMetric> find(String code);

    void save(ManualScheduleMetric item);

    boolean remove(String code);

    List<ManualScheduleMetric> list();
}
