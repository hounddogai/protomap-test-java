package com.acme.finance.leasing.renewal.assignment;

import java.util.List;
import java.util.Optional;

/** Keeps renewal assignments by code. */
public interface RenewalAssignmentStore {
    Optional<RenewalAssignment> find(String code);

    void save(RenewalAssignment item);

    boolean remove(String code);

    List<RenewalAssignment> list();
}
