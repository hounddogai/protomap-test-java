package com.acme.finance.fpna.headcountplan.adjustment;

import java.util.List;
import java.util.Optional;

/** Keeps headcount plan assignments by code. */
public interface HeadcountPlanAssignmentStore {
    Optional<HeadcountPlanAssignment> find(String code);

    void save(HeadcountPlanAssignment item);

    boolean remove(String code);

    List<HeadcountPlanAssignment> list();
}
