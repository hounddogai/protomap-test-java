package com.acme.finance.spendctl.policybreach.review;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal policy breach reviews by code. */
public interface SeasonalPolicyBreachReviewStore {
    Optional<SeasonalPolicyBreachReview> find(String code);

    void save(SeasonalPolicyBreachReview item);

    boolean remove(String code);

    List<SeasonalPolicyBreachReview> list();
}
