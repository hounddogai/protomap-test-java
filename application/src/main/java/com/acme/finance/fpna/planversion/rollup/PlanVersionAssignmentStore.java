package com.acme.finance.fpna.planversion.rollup;

import java.util.List;
import java.util.Optional;

/** Keeps plan version assignments by code. */
public interface PlanVersionAssignmentStore {
    Optional<PlanVersionAssignment> find(String code);

    void save(PlanVersionAssignment item);

    boolean remove(String code);

    List<PlanVersionAssignment> list();
}
