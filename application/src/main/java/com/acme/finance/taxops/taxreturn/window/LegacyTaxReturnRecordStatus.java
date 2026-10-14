package com.acme.finance.taxops.taxreturn.window;

/** Where a legacy tax return record is in its life cycle. */
public enum LegacyTaxReturnRecordStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    LegacyTaxReturnRecordStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
