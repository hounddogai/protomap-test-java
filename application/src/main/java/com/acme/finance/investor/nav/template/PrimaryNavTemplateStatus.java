package com.acme.finance.investor.nav.template;

/** Where a primary nav template is in its life cycle. */
public enum PrimaryNavTemplateStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PrimaryNavTemplateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
