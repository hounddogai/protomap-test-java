package com.acme.finance.credit.limitbreach.review;

/** Where a capped limit breach template is in its life cycle. */
public enum CappedLimitBreachTemplateStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    CappedLimitBreachTemplateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
