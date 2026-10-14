package com.acme.finance.investor.commitment.score;

/** One step of the capped commitment mapping calculation. */
public interface CappedCommitmentMappingAdjuster {
    String describe();

    double adjust(CappedCommitmentMapping item, double value);
}
