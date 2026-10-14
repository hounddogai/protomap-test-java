package com.acme.finance.fpna.planversion.recorditem;

import java.util.List;
import java.util.Optional;

/** Keeps weighted plan version segments by code. */
public interface WeightedPlanVersionSegmentStore {
    Optional<WeightedPlanVersionSegment> find(String code);

    void save(WeightedPlanVersionSegment item);

    boolean remove(String code);

    List<WeightedPlanVersionSegment> list();
}
