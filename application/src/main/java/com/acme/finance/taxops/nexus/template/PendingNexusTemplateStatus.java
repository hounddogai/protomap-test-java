package com.acme.finance.taxops.nexus.template;

/** Where a pending nexus template is in its life cycle. */
public enum PendingNexusTemplateStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PendingNexusTemplateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
