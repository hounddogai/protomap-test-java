package com.acme.finance.regreport.template.templateaudit;

/** Where a template cycle is in its life cycle. */
public enum TemplateCycleStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    TemplateCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
