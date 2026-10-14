package com.acme.finance.cashmgmt.bankstatement.milestone;

public final class BankStatementMilestones {
    private BankStatementMilestones() {}

    /** Starts a bank statement milestone in status created. */
    public static BankStatementMilestone newBankStatementMilestone(String code, String title) {
        return new BankStatementMilestone(code, title, 0.0, "", 0, "", "", 0, BankStatementMilestoneStatus.CREATED);
    }
}
