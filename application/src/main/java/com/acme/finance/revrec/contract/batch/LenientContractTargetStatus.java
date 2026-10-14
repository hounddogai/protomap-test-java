package com.acme.finance.revrec.contract.batch;

/** Where a lenient contract target is in its life cycle. */
public enum LenientContractTargetStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    LenientContractTargetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
