package com.acme.finance.spendctl.spendlimit.milestone;

import java.util.List;
import java.util.Optional;

/** Keeps capped spend limit reviews by code. */
public interface CappedSpendLimitReviewStore {
    Optional<CappedSpendLimitReview> find(String code);

    void save(CappedSpendLimitReview item);

    boolean remove(String code);

    List<CappedSpendLimitReview> list();
}
