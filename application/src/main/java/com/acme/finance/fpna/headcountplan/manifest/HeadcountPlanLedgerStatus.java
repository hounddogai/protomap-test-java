package com.acme.finance.fpna.headcountplan.manifest;

/** Where a headcount plan ledger is in its life cycle. */
public enum HeadcountPlanLedgerStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    HeadcountPlanLedgerStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
