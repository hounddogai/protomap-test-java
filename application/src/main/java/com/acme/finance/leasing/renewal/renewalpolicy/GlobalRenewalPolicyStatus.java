package com.acme.finance.leasing.renewal.renewalpolicy;

/** Where a global renewal policy is in its life cycle. */
public enum GlobalRenewalPolicyStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    GlobalRenewalPolicyStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
