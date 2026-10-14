package com.acme.finance.regreport.template.item;

/** Where a template item is in its life cycle. */
public enum TemplateItemStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    TemplateItemStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
