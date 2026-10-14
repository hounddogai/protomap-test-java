package com.acme.finance.credit.limitbreach.recorditem;

/** Where a limit breach record is in its life cycle. */
public enum LimitBreachRecordStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    LimitBreachRecordStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
