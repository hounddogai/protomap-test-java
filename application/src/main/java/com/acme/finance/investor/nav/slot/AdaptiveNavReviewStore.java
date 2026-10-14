package com.acme.finance.investor.nav.slot;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive nav reviews by code. */
public interface AdaptiveNavReviewStore {
    Optional<AdaptiveNavReview> find(String code);

    void save(AdaptiveNavReview item);

    boolean remove(String code);

    List<AdaptiveNavReview> list();
}
