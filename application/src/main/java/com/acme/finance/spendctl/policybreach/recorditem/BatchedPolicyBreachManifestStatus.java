package com.acme.finance.spendctl.policybreach.recorditem;

/** Where a batched policy breach manifest is in its life cycle. */
public enum BatchedPolicyBreachManifestStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    BatchedPolicyBreachManifestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
