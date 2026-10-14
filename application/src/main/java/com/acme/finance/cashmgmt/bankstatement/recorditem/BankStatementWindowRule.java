package com.acme.finance.cashmgmt.bankstatement.recorditem;

import java.util.List;

/** A rule a bank statement window must pass. Check returns its problems, or none. */
public interface BankStatementWindowRule {
    List<String> check(BankStatementWindow item);
}
