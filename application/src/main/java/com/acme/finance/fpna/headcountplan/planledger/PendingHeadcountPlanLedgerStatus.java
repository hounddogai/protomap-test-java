package com.acme.finance.fpna.headcountplan.planledger;

/** Where a pending headcount plan ledger is in its life cycle. */
public enum PendingHeadcountPlanLedgerStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    PendingHeadcountPlanLedgerStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
