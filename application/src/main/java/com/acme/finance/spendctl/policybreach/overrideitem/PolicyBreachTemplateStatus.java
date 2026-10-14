package com.acme.finance.spendctl.policybreach.overrideitem;

/** Where a policy breach template is in its life cycle. */
public enum PolicyBreachTemplateStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    PolicyBreachTemplateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
