package com.acme.finance.regreport.statutoryreturn.template;

/** Where a statutory return ledger is in its life cycle. */
public enum StatutoryReturnLedgerStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    StatutoryReturnLedgerStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
