package com.acme.finance.credit.rating.draft;

import java.util.List;
import java.util.Optional;

/** Keeps lenient rating forecasts by code. */
public interface LenientRatingForecastStore {
    Optional<LenientRatingForecast> find(String code);

    void save(LenientRatingForecast item);

    boolean remove(String code);

    List<LenientRatingForecast> list();
}
