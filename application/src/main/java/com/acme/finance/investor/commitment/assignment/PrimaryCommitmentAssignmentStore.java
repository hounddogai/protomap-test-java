package com.acme.finance.investor.commitment.assignment;

import java.util.List;
import java.util.Optional;

/** Keeps primary commitment assignments by code. */
public interface PrimaryCommitmentAssignmentStore {
    Optional<PrimaryCommitmentAssignment> find(String code);

    void save(PrimaryCommitmentAssignment item);

    boolean remove(String code);

    List<PrimaryCommitmentAssignment> list();
}
