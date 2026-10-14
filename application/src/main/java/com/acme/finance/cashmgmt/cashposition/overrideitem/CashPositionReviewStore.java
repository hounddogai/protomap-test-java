package com.acme.finance.cashmgmt.cashposition.overrideitem;

import java.util.List;
import java.util.Optional;

/** Keeps cash position reviews by code. */
public interface CashPositionReviewStore {
    Optional<CashPositionReview> find(String code);

    void save(CashPositionReview item);

    boolean remove(String code);

    List<CashPositionReview> list();
}
