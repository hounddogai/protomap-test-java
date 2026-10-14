package com.acme.finance.spendctl.policybreach.assignment;

import java.util.List;
import java.util.Optional;

/** Keeps lenient policy breach assignments by code. */
public interface LenientPolicyBreachAssignmentStore {
    Optional<LenientPolicyBreachAssignment> find(String code);

    void save(LenientPolicyBreachAssignment item);

    boolean remove(String code);

    List<LenientPolicyBreachAssignment> list();
}
