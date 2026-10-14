package com.acme.finance.credit.exposure.forecast;

import java.util.List;
import java.util.Optional;

/** Keeps capped exposure forecasts by code. */
public interface CappedExposureForecastStore {
    Optional<CappedExposureForecast> find(String code);

    void save(CappedExposureForecast item);

    boolean remove(String code);

    List<CappedExposureForecast> list();
}
