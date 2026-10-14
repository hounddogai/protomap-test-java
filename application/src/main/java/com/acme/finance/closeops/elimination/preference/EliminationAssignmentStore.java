package com.acme.finance.closeops.elimination.preference;

import java.util.List;
import java.util.Optional;

/** Keeps elimination assignments by code. */
public interface EliminationAssignmentStore {
    Optional<EliminationAssignment> find(String code);

    void save(EliminationAssignment item);

    boolean remove(String code);

    List<EliminationAssignment> list();
}
