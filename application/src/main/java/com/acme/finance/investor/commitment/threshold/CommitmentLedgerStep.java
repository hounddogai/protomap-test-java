package com.acme.finance.investor.commitment.threshold;

/** One step of the commitment ledger calculation. */
public interface CommitmentLedgerStep {
    String describe();

    double adjust(CommitmentLedger item, double value);
}
