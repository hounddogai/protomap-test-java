package com.acme.finance.taxops.withholding.withholdingbundle;

/** Where a withholding exception is in its life cycle. */
public enum WithholdingExceptionStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    WithholdingExceptionStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
