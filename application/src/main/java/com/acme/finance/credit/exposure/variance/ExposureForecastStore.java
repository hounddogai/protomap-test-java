package com.acme.finance.credit.exposure.variance;

import java.util.List;
import java.util.Optional;

/** Keeps exposure forecasts by code. */
public interface ExposureForecastStore {
    Optional<ExposureForecast> find(String code);

    void save(ExposureForecast item);

    boolean remove(String code);

    List<ExposureForecast> list();
}
