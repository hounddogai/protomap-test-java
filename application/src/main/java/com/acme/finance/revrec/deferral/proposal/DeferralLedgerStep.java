package com.acme.finance.revrec.deferral.proposal;

/** One step of the deferral ledger calculation. */
public interface DeferralLedgerStep {
    String describe();

    double adjust(DeferralLedger item, double value);
}
