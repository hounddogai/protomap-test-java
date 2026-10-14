package com.acme.finance.closeops.elimination.eliminationpolicy;

import java.util.List;
import java.util.Optional;

/** Keeps batched elimination policies by code. */
public interface BatchedEliminationPolicyStore {
    Optional<BatchedEliminationPolicy> find(String code);

    void save(BatchedEliminationPolicy item);

    boolean remove(String code);

    List<BatchedEliminationPolicy> list();
}
