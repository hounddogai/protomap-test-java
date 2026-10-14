package com.acme.finance.investor.commitment.mapping;

/** One step of the global commitment mapping calculation. */
public interface GlobalCommitmentMappingStep {
    String describe();

    double adjust(GlobalCommitmentMapping item, double value);
}
