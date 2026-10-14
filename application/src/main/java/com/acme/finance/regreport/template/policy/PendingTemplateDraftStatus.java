package com.acme.finance.regreport.template.policy;

/** Where a pending template draft is in its life cycle. */
public enum PendingTemplateDraftStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PendingTemplateDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
