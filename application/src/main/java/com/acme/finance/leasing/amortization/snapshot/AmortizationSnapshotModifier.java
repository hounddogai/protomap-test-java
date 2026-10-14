package com.acme.finance.leasing.amortization.snapshot;

/** One step of the amortization snapshot calculation. */
public interface AmortizationSnapshotModifier {
    String describe();

    double adjust(AmortizationSnapshot item, double value);
}
