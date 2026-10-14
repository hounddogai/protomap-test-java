package com.acme.finance.cashmgmt.forecast.template;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled forecast groups by code. */
public interface ScheduledForecastGroupStore {
    Optional<ScheduledForecastGroup> find(String code);

    void save(ScheduledForecastGroup item);

    boolean remove(String code);

    List<ScheduledForecastGroup> list();
}
