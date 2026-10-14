package com.acme.finance.investor.commitment.commitmenttarget;

import java.util.List;
import java.util.Optional;

/** Keeps batched commitment targets by code. */
public interface BatchedCommitmentTargetStore {
    Optional<BatchedCommitmentTarget> find(String code);

    void save(BatchedCommitmentTarget item);

    boolean remove(String code);

    List<BatchedCommitmentTarget> list();
}
