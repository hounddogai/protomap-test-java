package com.acme.finance.investor.capitalcall.manifest;

/** Where a capital call manifest is in its life cycle. */
public enum CapitalCallManifestStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    CapitalCallManifestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
