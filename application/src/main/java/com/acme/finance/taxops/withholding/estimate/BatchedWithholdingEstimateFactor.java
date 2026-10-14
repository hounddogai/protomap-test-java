package com.acme.finance.taxops.withholding.estimate;

/** One step of the batched withholding estimate calculation. */
public interface BatchedWithholdingEstimateFactor {
    String describe();

    double adjust(BatchedWithholdingEstimate item, double value);
}
