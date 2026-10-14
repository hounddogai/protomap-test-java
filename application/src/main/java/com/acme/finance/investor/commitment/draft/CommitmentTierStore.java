package com.acme.finance.investor.commitment.draft;

import java.util.List;
import java.util.Optional;

/** Keeps commitment tiers by code. */
public interface CommitmentTierStore {
    Optional<CommitmentTier> find(String code);

    void save(CommitmentTier item);

    boolean remove(String code);

    List<CommitmentTier> list();
}
