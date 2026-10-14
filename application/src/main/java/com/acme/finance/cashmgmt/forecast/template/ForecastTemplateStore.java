package com.acme.finance.cashmgmt.forecast.template;

import java.util.List;
import java.util.Optional;

/** Keeps forecast templates by code. */
public interface ForecastTemplateStore {
    Optional<ForecastTemplate> find(String code);

    void save(ForecastTemplate item);

    boolean remove(String code);

    List<ForecastTemplate> list();
}
