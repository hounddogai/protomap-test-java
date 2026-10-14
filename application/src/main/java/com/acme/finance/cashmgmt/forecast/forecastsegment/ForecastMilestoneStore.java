package com.acme.finance.cashmgmt.forecast.forecastsegment;

import java.util.List;
import java.util.Optional;

/** Keeps forecast milestones by code. */
public interface ForecastMilestoneStore {
    Optional<ForecastMilestone> find(String code);

    void save(ForecastMilestone item);

    boolean remove(String code);

    List<ForecastMilestone> list();
}
