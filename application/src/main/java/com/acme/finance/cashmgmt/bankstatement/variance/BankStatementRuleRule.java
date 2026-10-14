package com.acme.finance.cashmgmt.bankstatement.variance;

import java.util.List;

/** A rule a bank statement rule must pass. Check returns its problems, or none. */
public interface BankStatementRuleRule {
    List<String> check(BankStatementRule item);
}
