package com.acme.finance.credit.rating.seasonalratingwindow;

import java.util.List;
import java.util.Optional;

/** Keeps weighted rating batches by code. */
public interface WeightedRatingBatchStore {
    Optional<WeightedRatingBatch> find(String code);

    void save(WeightedRatingBatch item);

    boolean remove(String code);

    List<WeightedRatingBatch> list();
}
