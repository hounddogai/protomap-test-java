package com.acme.finance.cashmgmt.forecast.policy;

import java.util.List;
import java.util.Optional;

/** Keeps primary forecast items by code. */
public interface PrimaryForecastItemStore {
    Optional<PrimaryForecastItem> find(String code);

    void save(PrimaryForecastItem item);

    boolean remove(String code);

    List<PrimaryForecastItem> list();
}
