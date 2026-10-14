package com.acme.finance.leasing.renewal.review;

import java.util.List;
import java.util.Optional;

/** Keeps renewal reviews by code. */
public interface RenewalReviewStore {
    Optional<RenewalReview> find(String code);

    void save(RenewalReview item);

    boolean remove(String code);

    List<RenewalReview> list();
}
