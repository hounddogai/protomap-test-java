package com.acme.finance.cashmgmt.forecast.reservation;

import java.util.List;
import java.util.Optional;

/** Keeps forecast reviews by code. */
public interface ForecastReviewStore {
    Optional<ForecastReview> find(String code);

    void save(ForecastReview item);

    boolean remove(String code);

    List<ForecastReview> list();
}
