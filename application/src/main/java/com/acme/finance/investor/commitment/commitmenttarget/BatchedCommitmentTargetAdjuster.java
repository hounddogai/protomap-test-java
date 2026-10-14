package com.acme.finance.investor.commitment.commitmenttarget;

/** One step of the batched commitment target calculation. */
public interface BatchedCommitmentTargetAdjuster {
    String describe();

    double adjust(BatchedCommitmentTarget item, double value);
}
