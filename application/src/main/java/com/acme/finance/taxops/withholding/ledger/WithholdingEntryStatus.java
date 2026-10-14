package com.acme.finance.taxops.withholding.ledger;

/** Where a withholding entry is in its life cycle. */
public enum WithholdingEntryStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    WithholdingEntryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
