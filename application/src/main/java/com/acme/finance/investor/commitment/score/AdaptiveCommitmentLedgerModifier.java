package com.acme.finance.investor.commitment.score;

/** One step of the adaptive commitment ledger calculation. */
public interface AdaptiveCommitmentLedgerModifier {
    String describe();

    double adjust(AdaptiveCommitmentLedger item, double value);
}
