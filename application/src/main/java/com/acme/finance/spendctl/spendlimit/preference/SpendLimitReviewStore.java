package com.acme.finance.spendctl.spendlimit.preference;

import java.util.List;
import java.util.Optional;

/** Keeps spend limit reviews by code. */
public interface SpendLimitReviewStore {
    Optional<SpendLimitReview> find(String code);

    void save(SpendLimitReview item);

    boolean remove(String code);

    List<SpendLimitReview> list();
}
