package com.acme.finance.fpna.variance.metric;

/** One step of the variance entry calculation. */
public interface VarianceEntryModifier {
    String describe();

    double adjust(VarianceEntry item, double value);
}
