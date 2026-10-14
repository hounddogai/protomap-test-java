package com.acme.finance.leasing.amortization.amortizationcycle;

/** One step of the amortization segment calculation. */
public interface AmortizationSegmentModifier {
    String describe();

    double adjust(AmortizationSegment item, double value);
}
