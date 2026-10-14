package com.acme.finance.regreport.template.rule;

/** Where a weighted template baseline is in its life cycle. */
public enum WeightedTemplateBaselineStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    WeightedTemplateBaselineStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
