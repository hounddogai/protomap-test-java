package com.acme.finance.revrec.deferral.proposal;

import java.util.List;

/** A rule a deferral ledger must pass. Check returns its problems, or none. */
public interface DeferralLedgerRule {
    List<String> check(DeferralLedger item);
}
