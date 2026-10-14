package com.acme.finance.taxops.withholding.review;

import java.util.List;
import java.util.Optional;

/** Keeps withholding reviews by code. */
public interface WithholdingReviewStore {
    Optional<WithholdingReview> find(String code);

    void save(WithholdingReview item);

    boolean remove(String code);

    List<WithholdingReview> list();
}
