package com.acme.finance.investor.commitment.forecast;

import java.util.List;
import java.util.Optional;

/** Keeps commitment adjustments by code. */
public interface CommitmentAdjustmentStore {
    Optional<CommitmentAdjustment> find(String code);

    void save(CommitmentAdjustment item);

    boolean remove(String code);

    List<CommitmentAdjustment> list();
}
