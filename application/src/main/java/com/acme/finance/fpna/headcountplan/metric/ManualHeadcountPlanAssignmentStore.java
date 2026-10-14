package com.acme.finance.fpna.headcountplan.metric;

import java.util.List;
import java.util.Optional;

/** Keeps manual headcount plan assignments by code. */
public interface ManualHeadcountPlanAssignmentStore {
    Optional<ManualHeadcountPlanAssignment> find(String code);

    void save(ManualHeadcountPlanAssignment item);

    boolean remove(String code);

    List<ManualHeadcountPlanAssignment> list();
}
