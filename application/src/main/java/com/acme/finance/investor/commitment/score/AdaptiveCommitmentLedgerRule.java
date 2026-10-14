package com.acme.finance.investor.commitment.score;

import java.util.List;

/** A rule a adaptive commitment ledger must pass. Check returns its problems, or none. */
public interface AdaptiveCommitmentLedgerRule {
    List<String> check(AdaptiveCommitmentLedger item);
}
