package com.acme.finance.closeops.accrual.slot;

/** Where a global accrual slot is in its life cycle. */
public enum GlobalAccrualSlotStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    GlobalAccrualSlotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
