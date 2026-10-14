package com.acme.finance.regreport.template.policy;

/** Where a fallback template allocation is in its life cycle. */
public enum FallbackTemplateAllocationStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    FallbackTemplateAllocationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
