package com.acme.finance.taxops.withholding.withholdingrule;

/** Where a fallback withholding claim is in its life cycle. */
public enum FallbackWithholdingClaimStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    FallbackWithholdingClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
