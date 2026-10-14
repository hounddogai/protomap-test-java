package com.acme.finance.closeops.consolidation.review;

import java.util.List;
import java.util.Optional;

/** Keeps consolidation reviews by code. */
public interface ConsolidationReviewStore {
    Optional<ConsolidationReview> find(String code);

    void save(ConsolidationReview item);

    boolean remove(String code);

    List<ConsolidationReview> list();
}
