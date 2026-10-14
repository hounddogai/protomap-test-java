package com.acme.finance.investor.capitalcall.template;

/** Where a seasonal capital call template is in its life cycle. */
public enum SeasonalCapitalCallTemplateStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    SeasonalCapitalCallTemplateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
