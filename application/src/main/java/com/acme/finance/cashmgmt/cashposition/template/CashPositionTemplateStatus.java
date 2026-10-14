package com.acme.finance.cashmgmt.cashposition.template;

/** Where a cash position template is in its life cycle. */
public enum CashPositionTemplateStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    CashPositionTemplateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
