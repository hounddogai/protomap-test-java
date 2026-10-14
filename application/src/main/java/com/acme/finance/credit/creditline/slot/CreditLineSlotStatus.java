package com.acme.finance.credit.creditline.slot;

/** Where a credit line slot is in its life cycle. */
public enum CreditLineSlotStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    CreditLineSlotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
