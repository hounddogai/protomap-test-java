package com.acme.finance.regreport.filing.filingbaseline;

/** One step of the capped filing batch calculation. */
public interface CappedFilingBatchModifier {
    String describe();

    double adjust(CappedFilingBatch item, double value);
}
