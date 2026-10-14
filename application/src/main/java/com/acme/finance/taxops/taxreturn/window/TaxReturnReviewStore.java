package com.acme.finance.taxops.taxreturn.window;

import java.util.List;
import java.util.Optional;

/** Keeps tax return reviews by code. */
public interface TaxReturnReviewStore {
    Optional<TaxReturnReview> find(String code);

    void save(TaxReturnReview item);

    boolean remove(String code);

    List<TaxReturnReview> list();
}
