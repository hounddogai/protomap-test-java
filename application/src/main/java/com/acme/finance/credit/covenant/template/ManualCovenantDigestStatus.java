package com.acme.finance.credit.covenant.template;

/** Where a manual covenant digest is in its life cycle. */
public enum ManualCovenantDigestStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    ManualCovenantDigestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
