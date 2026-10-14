package com.acme.finance.credit.collateral.segment;

public final class CollateralSummaries {
    private CollateralSummaries() {}

    /** Starts a collateral summary in status draft. */
    public static CollateralSummary newCollateralSummary(String code, String title) {
        return new CollateralSummary(code, title, "", "", 0.0, 0.0, 0.0, "", CollateralSummaryStatus.DRAFT);
    }
}
