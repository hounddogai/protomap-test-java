package com.acme.finance.credit.rating.exception;

/** One step of the batched rating batch calculation. */
public interface BatchedRatingBatchStep {
    String describe();

    double adjust(BatchedRatingBatch item, double value);
}
