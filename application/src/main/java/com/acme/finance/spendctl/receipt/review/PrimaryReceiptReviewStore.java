package com.acme.finance.spendctl.receipt.review;

import java.util.List;
import java.util.Optional;

/** Keeps primary receipt reviews by code. */
public interface PrimaryReceiptReviewStore {
    Optional<PrimaryReceiptReview> find(String code);

    void save(PrimaryReceiptReview item);

    boolean remove(String code);

    List<PrimaryReceiptReview> list();
}
