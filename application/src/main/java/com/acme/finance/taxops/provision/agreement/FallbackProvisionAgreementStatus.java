package com.acme.finance.taxops.provision.agreement;

/** Where a fallback provision agreement is in its life cycle. */
public enum FallbackProvisionAgreementStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    FallbackProvisionAgreementStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
