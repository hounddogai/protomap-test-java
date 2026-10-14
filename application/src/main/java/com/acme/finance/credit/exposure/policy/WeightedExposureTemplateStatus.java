package com.acme.finance.credit.exposure.policy;

/** Where a weighted exposure template is in its life cycle. */
public enum WeightedExposureTemplateStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    WeightedExposureTemplateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
