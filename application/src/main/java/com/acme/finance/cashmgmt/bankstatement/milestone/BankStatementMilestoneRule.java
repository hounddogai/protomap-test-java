package com.acme.finance.cashmgmt.bankstatement.milestone;

import java.util.List;

/** A rule a bank statement milestone must pass. Check returns its problems, or none. */
public interface BankStatementMilestoneRule {
    List<String> check(BankStatementMilestone item);
}
