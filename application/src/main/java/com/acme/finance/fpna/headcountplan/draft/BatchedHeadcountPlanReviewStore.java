package com.acme.finance.fpna.headcountplan.draft;

import java.util.List;
import java.util.Optional;

/** Keeps batched headcount plan reviews by code. */
public interface BatchedHeadcountPlanReviewStore {
    Optional<BatchedHeadcountPlanReview> find(String code);

    void save(BatchedHeadcountPlanReview item);

    boolean remove(String code);

    List<BatchedHeadcountPlanReview> list();
}
