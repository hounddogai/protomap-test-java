package com.acme.finance.cashmgmt.bankstatement.digest;

import java.util.List;

/** A rule a bank statement target must pass. Check returns its problems, or none. */
public interface BankStatementTargetRule {
    List<String> check(BankStatementTarget item);
}
