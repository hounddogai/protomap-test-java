package com.acme.finance.regreport.validation.rollup;

/** Where a global validation claim is in its life cycle. */
public enum GlobalValidationClaimStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    GlobalValidationClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
