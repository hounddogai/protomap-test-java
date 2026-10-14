package com.acme.finance.credit.limitbreach.review;

import java.util.List;
import java.util.Optional;

/** Keeps limit breach reviews by code. */
public interface LimitBreachReviewStore {
    Optional<LimitBreachReview> find(String code);

    void save(LimitBreachReview item);

    boolean remove(String code);

    List<LimitBreachReview> list();
}
