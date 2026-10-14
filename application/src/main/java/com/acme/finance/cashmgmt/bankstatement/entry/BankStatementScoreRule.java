package com.acme.finance.cashmgmt.bankstatement.entry;

import java.util.List;

/** A rule a bank statement score must pass. Check returns its problems, or none. */
public interface BankStatementScoreRule {
    List<String> check(BankStatementScore item);
}
