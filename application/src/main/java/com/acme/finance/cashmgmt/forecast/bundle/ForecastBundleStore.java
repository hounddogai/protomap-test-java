package com.acme.finance.cashmgmt.forecast.bundle;

import java.util.List;
import java.util.Optional;

/** Keeps forecast bundles by code. */
public interface ForecastBundleStore {
    Optional<ForecastBundle> find(String code);

    void save(ForecastBundle item);

    boolean remove(String code);

    List<ForecastBundle> list();
}
