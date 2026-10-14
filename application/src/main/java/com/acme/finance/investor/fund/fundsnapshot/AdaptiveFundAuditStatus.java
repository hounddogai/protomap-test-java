package com.acme.finance.investor.fund.fundsnapshot;

/** Where a adaptive fund audit is in its life cycle. */
public enum AdaptiveFundAuditStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    AdaptiveFundAuditStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
