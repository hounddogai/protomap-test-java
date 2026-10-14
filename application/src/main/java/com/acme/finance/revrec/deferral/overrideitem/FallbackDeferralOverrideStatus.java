package com.acme.finance.revrec.deferral.overrideitem;

/** Where a fallback deferral override is in its life cycle. */
public enum FallbackDeferralOverrideStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    FallbackDeferralOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
