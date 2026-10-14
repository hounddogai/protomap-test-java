package com.acme.finance.cashmgmt.cashposition.segment;

import java.util.List;
import java.util.Optional;

/** Keeps weighted cash position segments by code. */
public interface WeightedCashPositionSegmentStore {
    Optional<WeightedCashPositionSegment> find(String code);

    void save(WeightedCashPositionSegment item);

    boolean remove(String code);

    List<WeightedCashPositionSegment> list();
}
