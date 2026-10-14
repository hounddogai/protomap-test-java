package com.acme.finance.taxops.provision.window;

/** Where a lenient provision window is in its life cycle. */
public enum LenientProvisionWindowStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    LenientProvisionWindowStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
