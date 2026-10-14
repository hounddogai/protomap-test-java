package com.acme.finance.regreport.statutoryreturn.template;

import java.util.List;

/** A rule a statutory return ledger must pass. Check returns its problems, or none. */
public interface StatutoryReturnLedgerRule {
    List<String> check(StatutoryReturnLedger item);
}
