package com.acme.finance.regreport.attestation.group;

/** Where a strict attestation notice is in its life cycle. */
public enum StrictAttestationNoticeStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    StrictAttestationNoticeStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
