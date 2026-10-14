package com.acme.finance.investor.capitalcall.request;

import java.util.List;
import java.util.Optional;

/** Keeps batched capital call reviews by code. */
public interface BatchedCapitalCallReviewStore {
    Optional<BatchedCapitalCallReview> find(String code);

    void save(BatchedCapitalCallReview item);

    boolean remove(String code);

    List<BatchedCapitalCallReview> list();
}
