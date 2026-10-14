package com.acme.finance.cashmgmt.bankstatement.digest;

import java.util.List;

/** A rule a pending bank statement estimate must pass. Check returns its problems, or none. */
public interface PendingBankStatementEstimateRule {
    List<String> check(PendingBankStatementEstimate item);
}
