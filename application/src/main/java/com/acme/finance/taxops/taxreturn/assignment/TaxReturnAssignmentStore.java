package com.acme.finance.taxops.taxreturn.assignment;

import java.util.List;
import java.util.Optional;

/** Keeps tax return assignments by code. */
public interface TaxReturnAssignmentStore {
    Optional<TaxReturnAssignment> find(String code);

    void save(TaxReturnAssignment item);

    boolean remove(String code);

    List<TaxReturnAssignment> list();
}
