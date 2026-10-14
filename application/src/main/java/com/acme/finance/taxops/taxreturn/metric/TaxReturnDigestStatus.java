package com.acme.finance.taxops.taxreturn.metric;

/** Where a tax return digest is in its life cycle. */
public enum TaxReturnDigestStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    TaxReturnDigestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
