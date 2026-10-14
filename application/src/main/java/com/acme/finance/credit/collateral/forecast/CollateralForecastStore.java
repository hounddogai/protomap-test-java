package com.acme.finance.credit.collateral.forecast;

import java.util.List;
import java.util.Optional;

/** Keeps collateral forecasts by code. */
public interface CollateralForecastStore {
    Optional<CollateralForecast> find(String code);

    void save(CollateralForecast item);

    boolean remove(String code);

    List<CollateralForecast> list();
}
