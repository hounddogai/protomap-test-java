package com.acme.finance.regreport.template.templatenotice;

/** Where a default template adjustment is in its life cycle. */
public enum DefaultTemplateAdjustmentStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    DefaultTemplateAdjustmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
