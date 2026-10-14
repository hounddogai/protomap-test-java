package com.acme.finance.revrec.contract.batch;

/** Where a contract batch is in its life cycle. */
public enum ContractBatchStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    ContractBatchStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
