package com.acme.finance.taxops.filing.variance;

/** One step of the batched filing baseline calculation. */
public interface BatchedFilingBaselineFactor {
    String describe();

    double adjust(BatchedFilingBaseline item, double value);
}
