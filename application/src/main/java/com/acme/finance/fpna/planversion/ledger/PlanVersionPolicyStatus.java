package com.acme.finance.fpna.planversion.ledger;

/** Where a plan version policy is in its life cycle. */
public enum PlanVersionPolicyStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    PlanVersionPolicyStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
