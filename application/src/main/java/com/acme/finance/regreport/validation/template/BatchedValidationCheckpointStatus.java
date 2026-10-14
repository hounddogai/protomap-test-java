package com.acme.finance.regreport.validation.template;

/** Where a batched validation checkpoint is in its life cycle. */
public enum BatchedValidationCheckpointStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    BatchedValidationCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
