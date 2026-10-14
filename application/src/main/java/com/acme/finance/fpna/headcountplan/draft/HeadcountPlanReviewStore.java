package com.acme.finance.fpna.headcountplan.draft;

import java.util.List;
import java.util.Optional;

/** Keeps headcount plan reviews by code. */
public interface HeadcountPlanReviewStore {
    Optional<HeadcountPlanReview> find(String code);

    void save(HeadcountPlanReview item);

    boolean remove(String code);

    List<HeadcountPlanReview> list();
}
