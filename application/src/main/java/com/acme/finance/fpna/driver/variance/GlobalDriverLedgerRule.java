package com.acme.finance.fpna.driver.variance;

import java.util.List;

/** A rule a global driver ledger must pass. Check returns its problems, or none. */
public interface GlobalDriverLedgerRule {
    List<String> check(GlobalDriverLedger item);
}
