package com.acme.finance.regreport.filing.ledger;

import java.util.List;

/** A rule a filing ledger must pass. Check returns its problems, or none. */
public interface FilingLedgerRule {
    List<String> check(FilingLedger item);
}
