package com.acme.finance.closeops.accrual.rule;

import java.util.List;
import java.util.Optional;

/** Keeps accrual assignments by code. */
public interface AccrualAssignmentStore {
    Optional<AccrualAssignment> find(String code);

    void save(AccrualAssignment item);

    boolean remove(String code);

    List<AccrualAssignment> list();
}
