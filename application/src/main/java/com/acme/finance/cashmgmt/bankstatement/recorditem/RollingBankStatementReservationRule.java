package com.acme.finance.cashmgmt.bankstatement.recorditem;

import java.util.List;

/** A rule a rolling bank statement reservation must pass. Check returns its problems, or none. */
public interface RollingBankStatementReservationRule {
    List<String> check(RollingBankStatementReservation item);
}
