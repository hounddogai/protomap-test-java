package com.acme.finance.regreport.statutoryreturn.returndraft;

/** Where a statutory return manifest is in its life cycle. */
public enum StatutoryReturnManifestStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    StatutoryReturnManifestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
