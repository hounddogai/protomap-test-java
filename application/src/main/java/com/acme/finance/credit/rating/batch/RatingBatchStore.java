package com.acme.finance.credit.rating.batch;

import java.util.List;
import java.util.Optional;

/** Keeps rating batches by code. */
public interface RatingBatchStore {
    Optional<RatingBatch> find(String code);

    void save(RatingBatch item);

    boolean remove(String code);

    List<RatingBatch> list();
}
