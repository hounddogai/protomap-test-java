package com.acme.finance.fpna.headcountplan.assignment;

import java.util.List;
import java.util.Optional;

/** Keeps default headcount plan assignments by code. */
public interface DefaultHeadcountPlanAssignmentStore {
    Optional<DefaultHeadcountPlanAssignment> find(String code);

    void save(DefaultHeadcountPlanAssignment item);

    boolean remove(String code);

    List<DefaultHeadcountPlanAssignment> list();
}
