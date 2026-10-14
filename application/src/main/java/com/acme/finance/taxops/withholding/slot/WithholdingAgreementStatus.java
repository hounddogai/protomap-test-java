package com.acme.finance.taxops.withholding.slot;

/** Where a withholding agreement is in its life cycle. */
public enum WithholdingAgreementStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    WithholdingAgreementStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
