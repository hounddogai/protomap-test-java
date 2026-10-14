package com.acme.finance.taxops.withholding.withholdingreview;

import java.util.List;
import java.util.Optional;

/** Keeps tiered withholding reviews by code. */
public interface TieredWithholdingReviewStore {
    Optional<TieredWithholdingReview> find(String code);

    void save(TieredWithholdingReview item);

    boolean remove(String code);

    List<TieredWithholdingReview> list();
}
