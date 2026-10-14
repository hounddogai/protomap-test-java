package com.acme.finance.taxops.withholding.ledger;

import java.util.List;

/** A rule a withholding ledger must pass. Check returns its problems, or none. */
public interface WithholdingLedgerRule {
    List<String> check(WithholdingLedger item);
}
