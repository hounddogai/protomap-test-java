package com.acme.finance.cashmgmt.forecast.draft;

import java.util.List;
import java.util.Optional;

/** Keeps forecast groups by code. */
public interface ForecastGroupStore {
    Optional<ForecastGroup> find(String code);

    void save(ForecastGroup item);

    boolean remove(String code);

    List<ForecastGroup> list();
}
