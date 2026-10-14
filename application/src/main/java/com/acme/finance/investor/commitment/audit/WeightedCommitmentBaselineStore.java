package com.acme.finance.investor.commitment.audit;

import java.util.List;
import java.util.Optional;

/** Keeps weighted commitment baselines by code. */
public interface WeightedCommitmentBaselineStore {
    Optional<WeightedCommitmentBaseline> find(String code);

    void save(WeightedCommitmentBaseline item);

    boolean remove(String code);

    List<WeightedCommitmentBaseline> list();
}
