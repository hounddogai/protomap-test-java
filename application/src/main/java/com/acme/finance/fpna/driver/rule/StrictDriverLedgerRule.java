package com.acme.finance.fpna.driver.rule;

import java.util.List;

/** A rule a strict driver ledger must pass. Check returns its problems, or none. */
public interface StrictDriverLedgerRule {
    List<String> check(StrictDriverLedger item);
}
