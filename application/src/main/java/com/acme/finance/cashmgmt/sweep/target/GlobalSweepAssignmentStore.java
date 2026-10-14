package com.acme.finance.cashmgmt.sweep.target;

import java.util.List;
import java.util.Optional;

/** Keeps global sweep assignments by code. */
public interface GlobalSweepAssignmentStore {
    Optional<GlobalSweepAssignment> find(String code);

    void save(GlobalSweepAssignment item);

    boolean remove(String code);

    List<GlobalSweepAssignment> list();
}
