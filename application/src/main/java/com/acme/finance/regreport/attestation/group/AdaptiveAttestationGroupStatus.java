package com.acme.finance.regreport.attestation.group;

/** Where a adaptive attestation group is in its life cycle. */
public enum AdaptiveAttestationGroupStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    AdaptiveAttestationGroupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
