package com.acme.finance.cashmgmt.pool.notice;

/** Where a pool notice is in its life cycle. */
public enum PoolNoticeStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    PoolNoticeStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
