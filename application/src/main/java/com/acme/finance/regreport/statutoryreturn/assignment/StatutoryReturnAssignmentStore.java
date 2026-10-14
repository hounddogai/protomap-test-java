package com.acme.finance.regreport.statutoryreturn.assignment;

import java.util.List;
import java.util.Optional;

/** Keeps statutory return assignments by code. */
public interface StatutoryReturnAssignmentStore {
    Optional<StatutoryReturnAssignment> find(String code);

    void save(StatutoryReturnAssignment item);

    boolean remove(String code);

    List<StatutoryReturnAssignment> list();
}
