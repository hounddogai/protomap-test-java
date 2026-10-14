package com.acme.finance.credit.collateral.collateralbundle;

/** Where a legacy collateral request is in its life cycle. */
public enum LegacyCollateralRequestStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    LegacyCollateralRequestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
