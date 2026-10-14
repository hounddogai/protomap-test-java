package com.acme.finance.investor.commitment.allocation;

/** One step of the commitment allocation calculation. */
public interface CommitmentAllocationFactor {
    String describe();

    double adjust(CommitmentAllocation item, double value);
}
