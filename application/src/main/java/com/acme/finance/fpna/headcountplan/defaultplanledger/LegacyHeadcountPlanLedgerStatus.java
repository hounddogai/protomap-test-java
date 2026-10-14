package com.acme.finance.fpna.headcountplan.defaultplanledger;

/** Where a legacy headcount plan ledger is in its life cycle. */
public enum LegacyHeadcountPlanLedgerStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    LegacyHeadcountPlanLedgerStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
