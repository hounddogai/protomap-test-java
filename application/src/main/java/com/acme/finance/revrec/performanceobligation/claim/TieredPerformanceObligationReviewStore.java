package com.acme.finance.revrec.performanceobligation.claim;

import java.util.List;
import java.util.Optional;

/** Keeps tiered performance obligation reviews by code. */
public interface TieredPerformanceObligationReviewStore {
    Optional<TieredPerformanceObligationReview> find(String code);

    void save(TieredPerformanceObligationReview item);

    boolean remove(String code);

    List<TieredPerformanceObligationReview> list();
}
