package com.acme.finance.taxops.taxlot.group;

import java.util.List;
import java.util.Optional;

/** Keeps tax lot forecasts by code. */
public interface TaxLotForecastStore {
    Optional<TaxLotForecast> find(String code);

    void save(TaxLotForecast item);

    boolean remove(String code);

    List<TaxLotForecast> list();
}
