package com.acme.finance.taxops.provision.provisionsummary;

/** Where a default provision preference is in its life cycle. */
public enum DefaultProvisionPreferenceStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    DefaultProvisionPreferenceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
