package com.acme.finance.closeops.elimination.variance;

import java.util.List;
import java.util.Optional;

/** Keeps batched elimination claims by code. */
public interface BatchedEliminationClaimStore {
    Optional<BatchedEliminationClaim> find(String code);

    void save(BatchedEliminationClaim item);

    boolean remove(String code);

    List<BatchedEliminationClaim> list();
}
