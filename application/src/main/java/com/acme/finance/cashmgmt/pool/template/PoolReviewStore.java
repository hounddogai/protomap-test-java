package com.acme.finance.cashmgmt.pool.template;

import java.util.List;
import java.util.Optional;

/** Keeps pool reviews by code. */
public interface PoolReviewStore {
    Optional<PoolReview> find(String code);

    void save(PoolReview item);

    boolean remove(String code);

    List<PoolReview> list();
}
