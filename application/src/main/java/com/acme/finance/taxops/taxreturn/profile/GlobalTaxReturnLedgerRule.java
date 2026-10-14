package com.acme.finance.taxops.taxreturn.profile;

import java.util.List;

/** A rule a global tax return ledger must pass. Check returns its problems, or none. */
public interface GlobalTaxReturnLedgerRule {
    List<String> check(GlobalTaxReturnLedger item);
}
