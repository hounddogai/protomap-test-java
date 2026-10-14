package com.acme.finance.investor.commitment.threshold;

import java.util.List;
import java.util.Optional;

/** Keeps default commitment thresholds by code. */
public interface DefaultCommitmentThresholdStore {
    Optional<DefaultCommitmentThreshold> find(String code);

    void save(DefaultCommitmentThreshold item);

    boolean remove(String code);

    List<DefaultCommitmentThreshold> list();
}
