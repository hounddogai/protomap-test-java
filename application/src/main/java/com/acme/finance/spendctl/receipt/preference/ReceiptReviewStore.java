package com.acme.finance.spendctl.receipt.preference;

import java.util.List;
import java.util.Optional;

/** Keeps receipt reviews by code. */
public interface ReceiptReviewStore {
    Optional<ReceiptReview> find(String code);

    void save(ReceiptReview item);

    boolean remove(String code);

    List<ReceiptReview> list();
}
