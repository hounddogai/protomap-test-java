package com.acme.finance.revrec.deferral.review;

import java.util.List;
import java.util.Optional;

/** Keeps deferral reviews by code. */
public interface DeferralReviewStore {
    Optional<DeferralReview> find(String code);

    void save(DeferralReview item);

    boolean remove(String code);

    List<DeferralReview> list();
}
