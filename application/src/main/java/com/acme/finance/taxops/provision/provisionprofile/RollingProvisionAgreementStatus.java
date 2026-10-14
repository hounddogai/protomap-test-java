package com.acme.finance.taxops.provision.provisionprofile;

/** Where a rolling provision agreement is in its life cycle. */
public enum RollingProvisionAgreementStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    RollingProvisionAgreementStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
