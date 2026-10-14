package com.acme.finance.cashmgmt.bankstatement.claim;

/** Where a scheduled bank statement claim is in its life cycle. */
public enum ScheduledBankStatementClaimStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ScheduledBankStatementClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
