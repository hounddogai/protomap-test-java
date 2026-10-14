package com.acme.finance.credit.limitbreach.review;

import java.util.List;

/** A rule a limit breach ledger must pass. Check returns its problems, or none. */
public interface LimitBreachLedgerRule {
    List<String> check(LimitBreachLedger item);
}
