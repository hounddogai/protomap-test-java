package com.acme.finance.investor.commitment.mapping;

/** One step of the commitment quota calculation. */
public interface CommitmentQuotaAdjuster {
    String describe();

    double adjust(CommitmentQuota item, double value);
}
