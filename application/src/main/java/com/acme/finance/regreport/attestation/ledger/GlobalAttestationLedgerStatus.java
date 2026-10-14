package com.acme.finance.regreport.attestation.ledger;

/** Where a global attestation ledger is in its life cycle. */
public enum GlobalAttestationLedgerStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    GlobalAttestationLedgerStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
