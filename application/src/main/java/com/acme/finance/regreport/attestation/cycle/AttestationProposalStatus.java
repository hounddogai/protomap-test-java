package com.acme.finance.regreport.attestation.cycle;

/** Where a attestation proposal is in its life cycle. */
public enum AttestationProposalStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    AttestationProposalStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
