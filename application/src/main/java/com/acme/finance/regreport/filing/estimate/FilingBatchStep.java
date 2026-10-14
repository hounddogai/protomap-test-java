package com.acme.finance.regreport.filing.estimate;

/** One step of the filing batch calculation. */
public interface FilingBatchStep {
    String describe();

    double adjust(FilingBatch item, double value);
}
