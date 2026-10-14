package com.acme.finance.regreport.validation.claim;

/** Where a scheduled validation claim is in its life cycle. */
public enum ScheduledValidationClaimStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ScheduledValidationClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
