package com.acme.finance.closeops.elimination.ledger;

import java.util.List;

/** A rule a elimination ledger must pass. Check returns its problems, or none. */
public interface EliminationLedgerRule {
    List<String> check(EliminationLedger item);
}
