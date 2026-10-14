package com.acme.finance.cashmgmt.bankstatement.draft;

import java.util.List;

/** A rule a bank statement estimate must pass. Check returns its problems, or none. */
public interface BankStatementEstimateRule {
    List<String> check(BankStatementEstimate item);
}
