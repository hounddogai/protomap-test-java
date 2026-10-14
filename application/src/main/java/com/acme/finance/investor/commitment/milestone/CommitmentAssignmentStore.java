package com.acme.finance.investor.commitment.milestone;

import java.util.List;
import java.util.Optional;

/** Keeps commitment assignments by code. */
public interface CommitmentAssignmentStore {
    Optional<CommitmentAssignment> find(String code);

    void save(CommitmentAssignment item);

    boolean remove(String code);

    List<CommitmentAssignment> list();
}
