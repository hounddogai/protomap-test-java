package com.acme.finance.taxops.taxreturn.draft;

/** Where a tax return exception is in its life cycle. */
public enum TaxReturnExceptionStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    TaxReturnExceptionStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
