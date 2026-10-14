package com.acme.finance.fpna.headcountplan.milestone;

import java.util.List;
import java.util.Optional;

/** Keeps headcount plan segments by code. */
public interface HeadcountPlanSegmentStore {
    Optional<HeadcountPlanSegment> find(String code);

    void save(HeadcountPlanSegment item);

    boolean remove(String code);

    List<HeadcountPlanSegment> list();
}
