package com.acme.finance.taxops.taxlot.preference;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal tax lot forecasts by code. */
public interface SeasonalTaxLotForecastStore {
    Optional<SeasonalTaxLotForecast> find(String code);

    void save(SeasonalTaxLotForecast item);

    boolean remove(String code);

    List<SeasonalTaxLotForecast> list();
}
