package com.acme.finance.investor.commitment.cycle;

/** One step of the lenient commitment cycle calculation. */
public interface LenientCommitmentCycleModifier {
    String describe();

    double adjust(LenientCommitmentCycle item, double value);
}
