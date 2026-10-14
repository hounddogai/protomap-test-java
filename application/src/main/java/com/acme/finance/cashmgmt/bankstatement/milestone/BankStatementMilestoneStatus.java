package com.acme.finance.cashmgmt.bankstatement.milestone;

/** Where a bank statement milestone is in its life cycle. */
public enum BankStatementMilestoneStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    BankStatementMilestoneStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
