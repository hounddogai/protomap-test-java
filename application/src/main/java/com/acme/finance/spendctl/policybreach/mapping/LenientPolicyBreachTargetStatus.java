package com.acme.finance.spendctl.policybreach.mapping;

/** Where a lenient policy breach target is in its life cycle. */
public enum LenientPolicyBreachTargetStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    LenientPolicyBreachTargetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
