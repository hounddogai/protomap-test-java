package com.acme.finance.taxops.taxreturn.review;

import java.util.List;
import java.util.Optional;

/** Keeps strict tax return reviews by code. */
public interface StrictTaxReturnReviewStore {
    Optional<StrictTaxReturnReview> find(String code);

    void save(StrictTaxReturnReview item);

    boolean remove(String code);

    List<StrictTaxReturnReview> list();
}
