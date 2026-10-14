package com.acme.finance.closeops.accrual.digest;

/** Where a scheduled accrual digest is in its life cycle. */
public enum ScheduledAccrualDigestStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ScheduledAccrualDigestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
