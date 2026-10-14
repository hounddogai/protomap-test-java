package com.acme.finance.credit.covenant.allocation;

/** Where a covenant policy is in its life cycle. */
public enum CovenantPolicyStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    CovenantPolicyStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
