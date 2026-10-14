package com.acme.finance.taxops.withholding.forecast;

import java.util.List;
import java.util.Optional;

/** Keeps withholding forecasts by code. */
public interface WithholdingForecastStore {
    Optional<WithholdingForecast> find(String code);

    void save(WithholdingForecast item);

    boolean remove(String code);

    List<WithholdingForecast> list();
}
