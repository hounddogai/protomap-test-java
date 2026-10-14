package com.acme.finance.credit.creditline.group;

/** One step of the credit line variance calculation. */
public interface CreditLineVarianceAdjuster {
    String describe();

    double adjust(CreditLineVariance item, double value);
}
