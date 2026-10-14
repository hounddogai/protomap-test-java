package com.acme.finance.credit.creditline.recorditem;

/** Where a credit line record is in its life cycle. */
public enum CreditLineRecordStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    CreditLineRecordStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
