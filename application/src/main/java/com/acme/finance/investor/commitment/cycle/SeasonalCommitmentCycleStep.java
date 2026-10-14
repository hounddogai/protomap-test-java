package com.acme.finance.investor.commitment.cycle;

/** One step of the seasonal commitment cycle calculation. */
public interface SeasonalCommitmentCycleStep {
    String describe();

    double adjust(SeasonalCommitmentCycle item, double value);
}
