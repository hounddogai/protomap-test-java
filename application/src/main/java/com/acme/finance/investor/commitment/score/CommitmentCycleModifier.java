package com.acme.finance.investor.commitment.score;

/** One step of the commitment cycle calculation. */
public interface CommitmentCycleModifier {
    String describe();

    double adjust(CommitmentCycle item, double value);
}
