package com.acme.finance.spendctl.policybreach.overrideitem;

/** Where a policy breach slot is in its life cycle. */
public enum PolicyBreachSlotStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    PolicyBreachSlotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
