package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import java.util.List;

/** A rule a bank statement preference must pass. Check returns its problems, or none. */
public interface BankStatementPreferenceRule {
    List<String> check(BankStatementPreference item);
}
