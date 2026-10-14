package com.acme.finance.taxops.taxreturn.assignment;

import java.util.List;
import java.util.Optional;

/** Keeps legacy tax return reviews by code. */
public interface LegacyTaxReturnReviewStore {
    Optional<LegacyTaxReturnReview> find(String code);

    void save(LegacyTaxReturnReview item);

    boolean remove(String code);

    List<LegacyTaxReturnReview> list();
}
