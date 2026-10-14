package com.acme.finance.credit.creditline.checkpoint;

/** Where a credit line exception is in its life cycle. */
public enum CreditLineExceptionStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    CreditLineExceptionStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
