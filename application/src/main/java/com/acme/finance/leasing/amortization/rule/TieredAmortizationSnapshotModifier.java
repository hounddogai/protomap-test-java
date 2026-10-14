package com.acme.finance.leasing.amortization.rule;

/** One step of the tiered amortization snapshot calculation. */
public interface TieredAmortizationSnapshotModifier {
    String describe();

    double adjust(TieredAmortizationSnapshot item, double value);
}
