package com.acme.finance.fpna.variance.variancedraft;

import java.util.List;
import java.util.Optional;

/** Keeps variance reviews by code. */
public interface VarianceReviewStore {
    Optional<VarianceReview> find(String code);

    void save(VarianceReview item);

    boolean remove(String code);

    List<VarianceReview> list();
}
