package com.acme.finance.regreport.template.templateaudit;

/** Where a template baseline is in its life cycle. */
public enum TemplateBaselineStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    TemplateBaselineStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
