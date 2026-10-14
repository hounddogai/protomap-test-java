package com.acme.finance.leasing.rightofuse.useplan;

import java.util.List;
import java.util.Optional;

/** Keeps batched right of use tiers by code. */
public interface BatchedRightOfUseTierStore {
    Optional<BatchedRightOfUseTier> find(String code);

    void save(BatchedRightOfUseTier item);

    boolean remove(String code);

    List<BatchedRightOfUseTier> list();
}
