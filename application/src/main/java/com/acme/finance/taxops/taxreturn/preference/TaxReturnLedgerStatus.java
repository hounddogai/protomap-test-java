package com.acme.finance.taxops.taxreturn.preference;

/** Where a tax return ledger is in its life cycle. */
public enum TaxReturnLedgerStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    TaxReturnLedgerStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
