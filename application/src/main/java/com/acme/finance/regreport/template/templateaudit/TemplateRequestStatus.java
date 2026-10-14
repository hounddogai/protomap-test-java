package com.acme.finance.regreport.template.templateaudit;

/** Where a template request is in its life cycle. */
public enum TemplateRequestStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    TemplateRequestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
