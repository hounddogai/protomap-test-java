package com.acme.finance.cashmgmt.cashposition.quota;

/** Where a cash position quota is in its life cycle. */
public enum CashPositionQuotaStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    CashPositionQuotaStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
