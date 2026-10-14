package com.acme.finance.credit.covenant.template;

import java.util.List;
import java.util.Optional;

/** Keeps covenant assignments by code. */
public interface CovenantAssignmentStore {
    Optional<CovenantAssignment> find(String code);

    void save(CovenantAssignment item);

    boolean remove(String code);

    List<CovenantAssignment> list();
}
