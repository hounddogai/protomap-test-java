package com.acme.finance.closeops.periodclose.rule;

import java.util.List;
import java.util.Optional;

/** Keeps period close assignments by code. */
public interface PeriodCloseAssignmentStore {
    Optional<PeriodCloseAssignment> find(String code);

    void save(PeriodCloseAssignment item);

    boolean remove(String code);

    List<PeriodCloseAssignment> list();
}
