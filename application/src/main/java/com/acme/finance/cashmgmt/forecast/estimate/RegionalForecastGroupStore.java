package com.acme.finance.cashmgmt.forecast.estimate;

import java.util.List;
import java.util.Optional;

/** Keeps regional forecast groups by code. */
public interface RegionalForecastGroupStore {
    Optional<RegionalForecastGroup> find(String code);

    void save(RegionalForecastGroup item);

    boolean remove(String code);

    List<RegionalForecastGroup> list();
}
