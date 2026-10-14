package com.acme.finance.regreport.statutoryreturn.returnestimate;

import java.util.List;

/** A rule a strict statutory return ledger must pass. Check returns its problems, or none. */
public interface StrictStatutoryReturnLedgerRule {
    List<String> check(StrictStatutoryReturnLedger item);
}
