package com.acme.finance.credit.creditline.segment;

import java.util.List;
import java.util.Optional;

/** Keeps weighted credit line segments by code. */
public interface WeightedCreditLineSegmentStore {
    Optional<WeightedCreditLineSegment> find(String code);

    void save(WeightedCreditLineSegment item);

    boolean remove(String code);

    List<WeightedCreditLineSegment> list();
}
