package com.acme.finance.credit.rating.rule;

import java.util.List;
import java.util.Optional;

/** Keeps global rating forecasts by code. */
public interface GlobalRatingForecastStore {
    Optional<GlobalRatingForecast> find(String code);

    void save(GlobalRatingForecast item);

    boolean remove(String code);

    List<GlobalRatingForecast> list();
}
