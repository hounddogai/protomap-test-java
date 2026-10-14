package com.acme.finance.investor.nav.review;

import java.util.List;
import java.util.Optional;

/** Keeps nav reviews by code. */
public interface NavReviewStore {
    Optional<NavReview> find(String code);

    void save(NavReview item);

    boolean remove(String code);

    List<NavReview> list();
}
