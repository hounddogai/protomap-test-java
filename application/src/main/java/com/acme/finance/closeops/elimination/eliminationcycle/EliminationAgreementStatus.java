package com.acme.finance.closeops.elimination.eliminationcycle;

/** Where a elimination agreement is in its life cycle. */
public enum EliminationAgreementStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    EliminationAgreementStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
