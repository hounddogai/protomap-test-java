package com.acme.finance.spendctl.spendlimit.proposal;

import java.util.List;

/** A rule a spend limit ledger must pass. Check returns its problems, or none. */
public interface SpendLimitLedgerRule {
    List<String> check(SpendLimitLedger item);
}
