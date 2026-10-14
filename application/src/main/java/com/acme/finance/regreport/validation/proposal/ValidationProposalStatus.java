package com.acme.finance.regreport.validation.proposal;

/** Where a validation proposal is in its life cycle. */
public enum ValidationProposalStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ValidationProposalStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
