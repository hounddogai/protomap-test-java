package com.acme.finance.leasing.amortization.cycle;

/** One step of the weighted amortization snapshot calculation. */
public interface WeightedAmortizationSnapshotModifier {
    String describe();

    double adjust(WeightedAmortizationSnapshot item, double value);
}
