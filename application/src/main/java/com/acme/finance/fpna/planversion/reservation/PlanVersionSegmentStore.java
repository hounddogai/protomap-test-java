package com.acme.finance.fpna.planversion.reservation;

import java.util.List;
import java.util.Optional;

/** Keeps plan version segments by code. */
public interface PlanVersionSegmentStore {
    Optional<PlanVersionSegment> find(String code);

    void save(PlanVersionSegment item);

    boolean remove(String code);

    List<PlanVersionSegment> list();
}
