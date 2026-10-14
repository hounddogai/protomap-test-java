package com.acme.finance.credit.rating.exception;

import java.util.List;
import java.util.Optional;

/** Keeps batched rating batches by code. */
public interface BatchedRatingBatchStore {
    Optional<BatchedRatingBatch> find(String code);

    void save(BatchedRatingBatch item);

    boolean remove(String code);

    List<BatchedRatingBatch> list();
}
