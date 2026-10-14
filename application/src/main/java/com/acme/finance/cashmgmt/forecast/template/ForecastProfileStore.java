package com.acme.finance.cashmgmt.forecast.template;

import java.util.List;
import java.util.Optional;

/** Keeps forecast profiles by code. */
public interface ForecastProfileStore {
    Optional<ForecastProfile> find(String code);

    void save(ForecastProfile item);

    boolean remove(String code);

    List<ForecastProfile> list();
}
