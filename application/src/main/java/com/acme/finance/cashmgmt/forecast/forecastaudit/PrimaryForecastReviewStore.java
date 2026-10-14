package com.acme.finance.cashmgmt.forecast.forecastaudit;

import java.util.List;
import java.util.Optional;

/** Keeps primary forecast reviews by code. */
public interface PrimaryForecastReviewStore {
    Optional<PrimaryForecastReview> find(String code);

    void save(PrimaryForecastReview item);

    boolean remove(String code);

    List<PrimaryForecastReview> list();
}
