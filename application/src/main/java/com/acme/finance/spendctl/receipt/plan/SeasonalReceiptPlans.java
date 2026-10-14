package com.acme.finance.spendctl.receipt.plan;

import java.util.HashMap;

public final class SeasonalReceiptPlans {
    private SeasonalReceiptPlans() {}

    /** Starts a seasonal receipt plan in status proposed. */
    public static SeasonalReceiptPlan newSeasonalReceiptPlan(String code, String title) {
        return new SeasonalReceiptPlan(
                code,
                title,
                "",
                "",
                false,
                0,
                0,
                new HashMap<>(),
                0.0,
                SeasonalReceiptPlanStatus.PROPOSED);
    }
}
