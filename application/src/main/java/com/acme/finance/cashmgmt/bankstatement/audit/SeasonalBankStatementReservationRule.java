package com.acme.finance.cashmgmt.bankstatement.audit;

import java.util.List;

/** A rule a seasonal bank statement reservation must pass. Check returns its problems, or none. */
public interface SeasonalBankStatementReservationRule {
    List<String> check(SeasonalBankStatementReservation item);
}
