package com.acme.finance.regreport.template.allocation;

/** Where a adaptive template slot is in its life cycle. */
public enum AdaptiveTemplateSlotStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    AdaptiveTemplateSlotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
