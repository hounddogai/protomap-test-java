package com.acme.finance.fpna.planversion.ledger;

/** Where a strict plan version ledger is in its life cycle. */
public enum StrictPlanVersionLedgerStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    StrictPlanVersionLedgerStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
