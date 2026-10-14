package com.acme.finance.regreport.statutoryreturn.assignment;

import java.util.List;

/** A rule a seasonal statutory return ledger must pass. Check returns its problems, or none. */
public interface SeasonalStatutoryReturnLedgerRule {
    List<String> check(SeasonalStatutoryReturnLedger item);
}
