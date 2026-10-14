package com.acme.finance.regreport.template.draft;

/** Where a pending template override is in its life cycle. */
public enum PendingTemplateOverrideStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PendingTemplateOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
