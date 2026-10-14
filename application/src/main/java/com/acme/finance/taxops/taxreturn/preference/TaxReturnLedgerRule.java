package com.acme.finance.taxops.taxreturn.preference;

import java.util.List;

/** A rule a tax return ledger must pass. Check returns its problems, or none. */
public interface TaxReturnLedgerRule {
    List<String> check(TaxReturnLedger item);
}
