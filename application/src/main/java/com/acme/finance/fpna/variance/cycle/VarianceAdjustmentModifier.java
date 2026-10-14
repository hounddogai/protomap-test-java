package com.acme.finance.fpna.variance.cycle;

/** One step of the variance adjustment calculation. */
public interface VarianceAdjustmentModifier {
    String describe();

    double adjust(VarianceAdjustment item, double value);
}
