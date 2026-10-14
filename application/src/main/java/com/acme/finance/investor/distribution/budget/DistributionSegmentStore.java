package com.acme.finance.investor.distribution.budget;

import java.util.List;
import java.util.Optional;

/** Keeps distribution segments by code. */
public interface DistributionSegmentStore {
    Optional<DistributionSegment> find(String code);

    void save(DistributionSegment item);

    boolean remove(String code);

    List<DistributionSegment> list();
}
