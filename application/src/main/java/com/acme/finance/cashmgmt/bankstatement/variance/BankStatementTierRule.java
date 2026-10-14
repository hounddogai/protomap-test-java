package com.acme.finance.cashmgmt.bankstatement.variance;

import java.util.List;

/** A rule a bank statement tier must pass. Check returns its problems, or none. */
public interface BankStatementTierRule {
    List<String> check(BankStatementTier item);
}
