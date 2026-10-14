package com.acme.finance.cashmgmt.bankstatement.rollup;

import java.util.List;

/** A rule a bank statement reservation must pass. Check returns its problems, or none. */
public interface BankStatementReservationRule {
    List<String> check(BankStatementReservation item);
}
