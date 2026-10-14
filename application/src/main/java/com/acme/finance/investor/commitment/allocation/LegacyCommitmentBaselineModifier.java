package com.acme.finance.investor.commitment.allocation;

/** One step of the legacy commitment baseline calculation. */
public interface LegacyCommitmentBaselineModifier {
    String describe();

    double adjust(LegacyCommitmentBaseline item, double value);
}
