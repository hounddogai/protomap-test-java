package com.acme.finance.regreport.statutoryreturn.group;

/** Where a statutory return audit is in its life cycle. */
public enum StatutoryReturnAuditStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    StatutoryReturnAuditStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
