package com.acme.finance.investor.commitment.baseline;

/** One step of the commitment preference calculation. */
public interface CommitmentPreferenceAdjuster {
    String describe();

    double adjust(CommitmentPreference item, double value);
}
