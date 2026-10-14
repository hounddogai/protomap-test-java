package com.acme.finance.spendctl.policybreach.draft;

/** Where a policy breach draft is in its life cycle. */
public enum PolicyBreachDraftStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    PolicyBreachDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
