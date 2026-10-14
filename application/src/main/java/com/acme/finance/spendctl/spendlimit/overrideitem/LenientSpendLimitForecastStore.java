package com.acme.finance.spendctl.spendlimit.overrideitem;

import java.util.List;
import java.util.Optional;

/** Keeps lenient spend limit forecasts by code. */
public interface LenientSpendLimitForecastStore {
    Optional<LenientSpendLimitForecast> find(String code);

    void save(LenientSpendLimitForecast item);

    boolean remove(String code);

    List<LenientSpendLimitForecast> list();
}
