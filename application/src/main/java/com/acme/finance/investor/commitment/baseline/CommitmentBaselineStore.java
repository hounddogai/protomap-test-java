package com.acme.finance.investor.commitment.baseline;

import java.util.List;
import java.util.Optional;

/** Keeps commitment baselines by code. */
public interface CommitmentBaselineStore {
    Optional<CommitmentBaseline> find(String code);

    void save(CommitmentBaseline item);

    boolean remove(String code);

    List<CommitmentBaseline> list();
}
