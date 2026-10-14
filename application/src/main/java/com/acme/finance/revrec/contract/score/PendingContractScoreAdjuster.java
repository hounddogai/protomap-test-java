package com.acme.finance.revrec.contract.score;

/** One step of the pending contract score calculation. */
public interface PendingContractScoreAdjuster {
    String describe();

    double adjust(PendingContractScore item, double value);
}
