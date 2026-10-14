package com.acme.finance.taxops.withholding.rule;

/** Where a batched withholding manifest is in its life cycle. */
public enum BatchedWithholdingManifestStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    BatchedWithholdingManifestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
