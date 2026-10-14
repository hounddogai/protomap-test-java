package com.acme.finance.cashmgmt.bankstatement.snapshot;

import java.util.List;

/** A rule a bank statement exception must pass. Check returns its problems, or none. */
public interface BankStatementExceptionRule {
    List<String> check(BankStatementException item);
}
