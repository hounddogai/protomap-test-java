package com.acme.finance.closeops.elimination.eliminationledger;

import java.util.List;

/** A rule a seasonal elimination ledger must pass. Check returns its problems, or none. */
public interface SeasonalEliminationLedgerRule {
    List<String> check(SeasonalEliminationLedger item);
}
