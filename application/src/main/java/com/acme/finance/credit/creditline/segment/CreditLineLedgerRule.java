package com.acme.finance.credit.creditline.segment;

import java.util.List;

/** A rule a credit line ledger must pass. Check returns its problems, or none. */
public interface CreditLineLedgerRule {
    List<String> check(CreditLineLedger item);
}
