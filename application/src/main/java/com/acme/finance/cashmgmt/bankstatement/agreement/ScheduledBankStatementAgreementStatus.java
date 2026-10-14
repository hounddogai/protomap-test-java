package com.acme.finance.cashmgmt.bankstatement.agreement;

/** Where a scheduled bank statement agreement is in its life cycle. */
public enum ScheduledBankStatementAgreementStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ScheduledBankStatementAgreementStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
