package com.acme.finance.revrec.contract.cycle;

/** Where a contract assignment is in its life cycle. */
public enum ContractAssignmentStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    ContractAssignmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
