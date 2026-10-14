package com.acme.finance.regreport.attestation.mapping;

/** Where a strict attestation draft is in its life cycle. */
public enum StrictAttestationDraftStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    StrictAttestationDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
