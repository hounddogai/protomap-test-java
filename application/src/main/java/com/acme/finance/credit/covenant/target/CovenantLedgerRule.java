package com.acme.finance.credit.covenant.target;

import java.util.List;

/** A rule a covenant ledger must pass. Check returns its problems, or none. */
public interface CovenantLedgerRule {
    List<String> check(CovenantLedger item);
}
