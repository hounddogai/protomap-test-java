package com.acme.finance.cashmgmt.bankstatement.agreement;

import java.util.List;

/** A rule a bank statement schedule must pass. Check returns its problems, or none. */
public interface BankStatementScheduleRule {
    List<String> check(BankStatementSchedule item);
}
