package com.acme.finance.spendctl.spendlimit.limitrule;

import java.util.List;
import java.util.Optional;

/** Keeps rolling spend limit reviews by code. */
public interface RollingSpendLimitReviewStore {
    Optional<RollingSpendLimitReview> find(String code);

    void save(RollingSpendLimitReview item);

    boolean remove(String code);

    List<RollingSpendLimitReview> list();
}
