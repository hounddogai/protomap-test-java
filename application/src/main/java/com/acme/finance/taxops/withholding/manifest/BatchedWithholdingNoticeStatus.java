package com.acme.finance.taxops.withholding.manifest;

/** Where a batched withholding notice is in its life cycle. */
public enum BatchedWithholdingNoticeStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    BatchedWithholdingNoticeStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
