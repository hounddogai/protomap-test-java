package com.acme.finance.taxops.withholding.withholdingreview;

/** One step of the weighted withholding request calculation. */
public interface WeightedWithholdingRequestFactor {
    String describe();

    double adjust(WeightedWithholdingRequest item, double value);
}
