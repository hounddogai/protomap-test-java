package com.acme.finance.investor.commitment.target;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled commitment thresholds by code. */
public interface ScheduledCommitmentThresholdStore {
    Optional<ScheduledCommitmentThreshold> find(String code);

    void save(ScheduledCommitmentThreshold item);

    boolean remove(String code);

    List<ScheduledCommitmentThreshold> list();
}
