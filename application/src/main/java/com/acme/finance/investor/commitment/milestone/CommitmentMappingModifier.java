package com.acme.finance.investor.commitment.milestone;

/** One step of the commitment mapping calculation. */
public interface CommitmentMappingModifier {
    String describe();

    double adjust(CommitmentMapping item, double value);
}
