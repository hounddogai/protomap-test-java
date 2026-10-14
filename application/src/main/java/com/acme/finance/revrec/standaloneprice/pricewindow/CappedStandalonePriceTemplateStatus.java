package com.acme.finance.revrec.standaloneprice.pricewindow;

/** Where a capped standalone price template is in its life cycle. */
public enum CappedStandalonePriceTemplateStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    CappedStandalonePriceTemplateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
