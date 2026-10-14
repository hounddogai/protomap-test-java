package com.acme.finance.revrec.contract.segment;

/** Where a default contract bundle is in its life cycle. */
public enum DefaultContractBundleStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    DefaultContractBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
