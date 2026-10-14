package com.acme.finance.investor.allocation.assignment;

import java.util.List;
import java.util.Optional;

/** Keeps allocation assignments by code. */
public interface AllocationAssignmentStore {
    Optional<AllocationAssignment> find(String code);

    void save(AllocationAssignment item);

    boolean remove(String code);

    List<AllocationAssignment> list();
}
