package com.acme.finance.credit.creditline.milestone;

import java.util.List;
import java.util.Optional;

/** Keeps credit line reviews by code. */
public interface CreditLineReviewStore {
    Optional<CreditLineReview> find(String code);

    void save(CreditLineReview item);

    boolean remove(String code);

    List<CreditLineReview> list();
}
