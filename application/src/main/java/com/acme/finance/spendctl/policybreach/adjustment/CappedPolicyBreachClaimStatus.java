package com.acme.finance.spendctl.policybreach.adjustment;

/** Where a capped policy breach claim is in its life cycle. */
public enum CappedPolicyBreachClaimStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    CappedPolicyBreachClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
