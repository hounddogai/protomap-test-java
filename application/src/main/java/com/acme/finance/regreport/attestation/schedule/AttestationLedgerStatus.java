package com.acme.finance.regreport.attestation.schedule;

/** Where a attestation ledger is in its life cycle. */
public enum AttestationLedgerStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    AttestationLedgerStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
