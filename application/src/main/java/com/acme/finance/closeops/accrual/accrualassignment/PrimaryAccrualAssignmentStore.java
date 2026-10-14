package com.acme.finance.closeops.accrual.accrualassignment;

import java.util.List;
import java.util.Optional;

/** Keeps primary accrual assignments by code. */
public interface PrimaryAccrualAssignmentStore {
    Optional<PrimaryAccrualAssignment> find(String code);

    void save(PrimaryAccrualAssignment item);

    boolean remove(String code);

    List<PrimaryAccrualAssignment> list();
}
