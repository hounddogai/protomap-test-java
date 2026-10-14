package com.acme.finance.revrec.schedule.globalschedulebatch;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal schedule metrics by code. */
public interface SeasonalScheduleMetricStore {
    Optional<SeasonalScheduleMetric> find(String code);

    void save(SeasonalScheduleMetric item);

    boolean remove(String code);

    List<SeasonalScheduleMetric> list();
}
