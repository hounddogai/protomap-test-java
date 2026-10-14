package com.acme.finance.credit.rating.request;

import java.util.List;
import java.util.Optional;

/** Keeps rating forecasts by code. */
public interface RatingForecastStore {
    Optional<RatingForecast> find(String code);

    void save(RatingForecast item);

    boolean remove(String code);

    List<RatingForecast> list();
}
