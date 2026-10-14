package com.acme.finance.cashmgmt.sweep.sweepcycle;

import java.util.List;
import java.util.Optional;

/** Keeps sweep assignments by code. */
public interface SweepAssignmentStore {
    Optional<SweepAssignment> find(String code);

    void save(SweepAssignment item);

    boolean remove(String code);

    List<SweepAssignment> list();
}
