package com.acme.finance.cashmgmt.bankstatement.entry;

import java.util.List;

/** A rule a bank statement policy must pass. Check returns its problems, or none. */
public interface BankStatementPolicyRule {
    List<String> check(BankStatementPolicy item);
}
