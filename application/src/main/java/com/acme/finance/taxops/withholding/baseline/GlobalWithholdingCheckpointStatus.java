package com.acme.finance.taxops.withholding.baseline;

/** Where a global withholding checkpoint is in its life cycle. */
public enum GlobalWithholdingCheckpointStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    GlobalWithholdingCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
