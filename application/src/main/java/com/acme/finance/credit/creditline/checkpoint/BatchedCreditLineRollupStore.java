package com.acme.finance.credit.creditline.checkpoint;

import java.util.List;
import java.util.Optional;

/** Keeps batched credit line rollups by code. */
public interface BatchedCreditLineRollupStore {
    Optional<BatchedCreditLineRollup> find(String code);

    void save(BatchedCreditLineRollup item);

    boolean remove(String code);

    List<BatchedCreditLineRollup> list();
}
