package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import java.util.List;

/** A rule a bank statement request must pass. Check returns its problems, or none. */
public interface BankStatementRequestRule {
    List<String> check(BankStatementRequest item);
}
