package com.acme.finance.fpna.allocation.overrideitem;

import java.util.List;
import java.util.Optional;

/** Keeps allocation reviews by code. */
public interface AllocationReviewStore {
    Optional<AllocationReview> find(String code);

    void save(AllocationReview item);

    boolean remove(String code);

    List<AllocationReview> list();
}
