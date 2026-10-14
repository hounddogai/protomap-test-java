package com.acme.finance.investor.commitment.target;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal commitment assignments by code. */
public interface SeasonalCommitmentAssignmentStore {
    Optional<SeasonalCommitmentAssignment> find(String code);

    void save(SeasonalCommitmentAssignment item);

    boolean remove(String code);

    List<SeasonalCommitmentAssignment> list();
}
