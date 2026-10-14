package com.acme.finance.investor.commitment.allocation;

import java.util.List;
import java.util.Optional;

/** Keeps legacy commitment baselines by code. */
public interface LegacyCommitmentBaselineStore {
    Optional<LegacyCommitmentBaseline> find(String code);

    void save(LegacyCommitmentBaseline item);

    boolean remove(String code);

    List<LegacyCommitmentBaseline> list();
}
