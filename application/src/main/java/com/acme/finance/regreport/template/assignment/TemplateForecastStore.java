package com.acme.finance.regreport.template.assignment;

import java.util.List;
import java.util.Optional;

/** Keeps template forecasts by code. */
public interface TemplateForecastStore {
    Optional<TemplateForecast> find(String code);

    void save(TemplateForecast item);

    boolean remove(String code);

    List<TemplateForecast> list();
}
