package com.acme.finance.regreport.template.profile;

/** Where a lenient template milestone is in its life cycle. */
public enum LenientTemplateMilestoneStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    LenientTemplateMilestoneStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
