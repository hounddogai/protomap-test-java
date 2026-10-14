package com.acme.finance.investor.commitment.commitmenttarget;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal commitment thresholds by code. */
public interface SeasonalCommitmentThresholdStore {
    Optional<SeasonalCommitmentThreshold> find(String code);

    void save(SeasonalCommitmentThreshold item);

    boolean remove(String code);

    List<SeasonalCommitmentThreshold> list();
}
