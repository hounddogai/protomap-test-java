package com.acme.finance.investor.commitment.threshold;

import java.util.List;

/** A rule a commitment ledger must pass. Check returns its problems, or none. */
public interface CommitmentLedgerRule {
    List<String> check(CommitmentLedger item);
}
