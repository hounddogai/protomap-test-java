package com.acme.finance.credit.limitbreach.preference;

/** Where a lenient limit breach preference is in its life cycle. */
public enum LenientLimitBreachPreferenceStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    LenientLimitBreachPreferenceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
