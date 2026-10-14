package com.acme.finance.taxops.provision.provisionpreference;

/** Where a provision audit is in its life cycle. */
public enum ProvisionAuditStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    ProvisionAuditStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
