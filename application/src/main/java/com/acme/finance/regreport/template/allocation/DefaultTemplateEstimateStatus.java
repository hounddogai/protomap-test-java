package com.acme.finance.regreport.template.allocation;

/** Where a default template estimate is in its life cycle. */
public enum DefaultTemplateEstimateStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    DefaultTemplateEstimateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
