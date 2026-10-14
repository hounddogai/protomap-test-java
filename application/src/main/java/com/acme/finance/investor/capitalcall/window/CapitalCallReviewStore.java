package com.acme.finance.investor.capitalcall.window;

import java.util.List;
import java.util.Optional;

/** Keeps capital call reviews by code. */
public interface CapitalCallReviewStore {
    Optional<CapitalCallReview> find(String code);

    void save(CapitalCallReview item);

    boolean remove(String code);

    List<CapitalCallReview> list();
}
