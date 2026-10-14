package com.acme.finance.closeops.accrual.assignment;

import java.util.List;
import java.util.Optional;

/** Keeps global accrual assignments by code. */
public interface GlobalAccrualAssignmentStore {
    Optional<GlobalAccrualAssignment> find(String code);

    void save(GlobalAccrualAssignment item);

    boolean remove(String code);

    List<GlobalAccrualAssignment> list();
}
