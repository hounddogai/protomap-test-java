package com.acme.finance.closeops.accrual.accrualassignment;

/** Where a manual accrual digest is in its life cycle. */
public enum ManualAccrualDigestStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    ManualAccrualDigestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
