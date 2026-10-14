package com.acme.finance.taxops.taxreturn.returnpolicy;

import java.util.List;

/** A rule a lenient tax return ledger must pass. Check returns its problems, or none. */
public interface LenientTaxReturnLedgerRule {
    List<String> check(LenientTaxReturnLedger item);
}
