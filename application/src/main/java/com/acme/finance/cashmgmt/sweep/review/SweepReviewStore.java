package com.acme.finance.cashmgmt.sweep.review;

import java.util.List;
import java.util.Optional;

/** Keeps sweep reviews by code. */
public interface SweepReviewStore {
    Optional<SweepReview> find(String code);

    void save(SweepReview item);

    boolean remove(String code);

    List<SweepReview> list();
}
