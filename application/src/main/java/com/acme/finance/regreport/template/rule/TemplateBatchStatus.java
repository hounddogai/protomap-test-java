package com.acme.finance.regreport.template.rule;

/** Where a template batch is in its life cycle. */
public enum TemplateBatchStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    TemplateBatchStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
