package com.acme.finance.spendctl.spendlimit.notice;

import java.util.List;
import java.util.Optional;

/** Keeps default spend limit reviews by code. */
public interface DefaultSpendLimitReviewStore {
    Optional<DefaultSpendLimitReview> find(String code);

    void save(DefaultSpendLimitReview item);

    boolean remove(String code);

    List<DefaultSpendLimitReview> list();
}
