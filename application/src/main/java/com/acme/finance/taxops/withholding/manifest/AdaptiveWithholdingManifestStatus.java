package com.acme.finance.taxops.withholding.manifest;

/** Where a adaptive withholding manifest is in its life cycle. */
public enum AdaptiveWithholdingManifestStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    AdaptiveWithholdingManifestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
