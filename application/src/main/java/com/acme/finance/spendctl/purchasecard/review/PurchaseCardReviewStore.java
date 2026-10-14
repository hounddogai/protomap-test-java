package com.acme.finance.spendctl.purchasecard.review;

import java.util.List;
import java.util.Optional;

/** Keeps purchase card reviews by code. */
public interface PurchaseCardReviewStore {
    Optional<PurchaseCardReview> find(String code);

    void save(PurchaseCardReview item);

    boolean remove(String code);

    List<PurchaseCardReview> list();
}
