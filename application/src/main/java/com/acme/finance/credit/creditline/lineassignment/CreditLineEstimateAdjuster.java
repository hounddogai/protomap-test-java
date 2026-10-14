package com.acme.finance.credit.creditline.lineassignment;

/** One step of the credit line estimate calculation. */
public interface CreditLineEstimateAdjuster {
    String describe();

    double adjust(CreditLineEstimate item, double value);
}
