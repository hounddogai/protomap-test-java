package com.acme.finance.credit.covenant.covenantrecord;

/** Where a legacy covenant target is in its life cycle. */
public enum LegacyCovenantTargetStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    LegacyCovenantTargetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
