package com.acme.finance.closeops.periodclose.budget;

import java.util.List;

/** A rule a period close ledger must pass. Check returns its problems, or none. */
public interface PeriodCloseLedgerRule {
    List<String> check(PeriodCloseLedger item);
}
