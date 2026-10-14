package com.acme.finance.investor.commitment.digest;

import java.util.List;
import java.util.Optional;

/** Keeps regional commitment assignments by code. */
public interface RegionalCommitmentAssignmentStore {
    Optional<RegionalCommitmentAssignment> find(String code);

    void save(RegionalCommitmentAssignment item);

    boolean remove(String code);

    List<RegionalCommitmentAssignment> list();
}
