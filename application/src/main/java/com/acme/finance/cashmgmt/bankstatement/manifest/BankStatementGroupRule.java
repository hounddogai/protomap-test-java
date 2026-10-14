package com.acme.finance.cashmgmt.bankstatement.manifest;

import java.util.List;

/** A rule a bank statement group must pass. Check returns its problems, or none. */
public interface BankStatementGroupRule {
    List<String> check(BankStatementGroup item);
}
