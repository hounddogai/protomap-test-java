package com.acme.finance.regreport.attestation.preference;

/** Where a attestation summary is in its life cycle. */
public enum AttestationSummaryStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    AttestationSummaryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
