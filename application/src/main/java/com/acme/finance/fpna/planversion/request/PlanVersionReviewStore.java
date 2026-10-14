package com.acme.finance.fpna.planversion.request;

import java.util.List;
import java.util.Optional;

/** Keeps plan version reviews by code. */
public interface PlanVersionReviewStore {
    Optional<PlanVersionReview> find(String code);

    void save(PlanVersionReview item);

    boolean remove(String code);

    List<PlanVersionReview> list();
}
