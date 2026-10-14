package com.acme.finance.closeops.elimination.ledger;

/** Where a elimination batch is in its life cycle. */
public enum EliminationBatchStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    EliminationBatchStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
