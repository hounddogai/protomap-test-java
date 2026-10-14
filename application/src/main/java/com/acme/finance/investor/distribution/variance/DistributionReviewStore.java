package com.acme.finance.investor.distribution.variance;

import java.util.List;
import java.util.Optional;

/** Keeps distribution reviews by code. */
public interface DistributionReviewStore {
    Optional<DistributionReview> find(String code);

    void save(DistributionReview item);

    boolean remove(String code);

    List<DistributionReview> list();
}
