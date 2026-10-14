package com.acme.finance.taxops.provision.schedule;

/** Where a provision agreement is in its life cycle. */
public enum ProvisionAgreementStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ProvisionAgreementStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
