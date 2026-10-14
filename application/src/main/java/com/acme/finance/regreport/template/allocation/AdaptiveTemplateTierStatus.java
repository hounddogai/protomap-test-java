package com.acme.finance.regreport.template.allocation;

/** Where a adaptive template tier is in its life cycle. */
public enum AdaptiveTemplateTierStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    AdaptiveTemplateTierStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
