package com.acme.finance.credit.limitbreach.review;

/** Where a limit breach template is in its life cycle. */
public enum LimitBreachTemplateStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    LimitBreachTemplateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
