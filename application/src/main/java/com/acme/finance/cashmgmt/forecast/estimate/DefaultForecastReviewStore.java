package com.acme.finance.cashmgmt.forecast.estimate;

import java.util.List;
import java.util.Optional;

/** Keeps default forecast reviews by code. */
public interface DefaultForecastReviewStore {
    Optional<DefaultForecastReview> find(String code);

    void save(DefaultForecastReview item);

    boolean remove(String code);

    List<DefaultForecastReview> list();
}
