package com.acme.finance.investor.commitment.quota;

import java.util.List;
import java.util.Optional;

/** Keeps weighted commitment profiles by code. */
public interface WeightedCommitmentProfileStore {
    Optional<WeightedCommitmentProfile> find(String code);

    void save(WeightedCommitmentProfile item);

    boolean remove(String code);

    List<WeightedCommitmentProfile> list();
}
