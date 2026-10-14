package com.acme.finance.investor.fund.assignment;

/** Where a fund template is in its life cycle. */
public enum FundTemplateStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    FundTemplateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
