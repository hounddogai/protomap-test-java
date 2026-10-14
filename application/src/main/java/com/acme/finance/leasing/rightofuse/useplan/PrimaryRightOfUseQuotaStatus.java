package com.acme.finance.leasing.rightofuse.useplan;

/** Where a primary right of use quota is in its life cycle. */
public enum PrimaryRightOfUseQuotaStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    PrimaryRightOfUseQuotaStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
