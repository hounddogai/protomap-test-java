package com.acme.finance.spendctl.policybreach.manualbreachwindow;

/** Where a legacy policy breach window is in its life cycle. */
public enum LegacyPolicyBreachWindowStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    LegacyPolicyBreachWindowStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
