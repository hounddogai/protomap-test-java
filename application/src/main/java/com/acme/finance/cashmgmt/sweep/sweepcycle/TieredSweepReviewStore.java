package com.acme.finance.cashmgmt.sweep.sweepcycle;

import java.util.List;
import java.util.Optional;

/** Keeps tiered sweep reviews by code. */
public interface TieredSweepReviewStore {
    Optional<TieredSweepReview> find(String code);

    void save(TieredSweepReview item);

    boolean remove(String code);

    List<TieredSweepReview> list();
}
