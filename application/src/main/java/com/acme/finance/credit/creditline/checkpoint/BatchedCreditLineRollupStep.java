package com.acme.finance.credit.creditline.checkpoint;

/** One step of the batched credit line rollup calculation. */
public interface BatchedCreditLineRollupStep {
    String describe();

    double adjust(BatchedCreditLineRollup item, double value);
}
