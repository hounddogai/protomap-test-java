package com.acme.finance.taxops.taxreturn.returngroup;

/** Where a regional tax return profile is in its life cycle. */
public enum RegionalTaxReturnProfileStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    RegionalTaxReturnProfileStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
