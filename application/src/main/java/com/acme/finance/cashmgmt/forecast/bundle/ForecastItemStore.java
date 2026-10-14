package com.acme.finance.cashmgmt.forecast.bundle;

import java.util.List;
import java.util.Optional;

/** Keeps forecast items by code. */
public interface ForecastItemStore {
    Optional<ForecastItem> find(String code);

    void save(ForecastItem item);

    boolean remove(String code);

    List<ForecastItem> list();
}
