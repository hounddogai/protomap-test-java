package com.acme.finance.taxops.taxlot.review;

import java.util.List;
import java.util.Optional;

/** Keeps pending tax lot reviews by code. */
public interface PendingTaxLotReviewStore {
    Optional<PendingTaxLotReview> find(String code);

    void save(PendingTaxLotReview item);

    boolean remove(String code);

    List<PendingTaxLotReview> list();
}
