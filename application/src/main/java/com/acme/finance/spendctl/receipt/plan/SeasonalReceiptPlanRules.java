package com.acme.finance.spendctl.receipt.plan;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalReceiptPlanRules {
    private SeasonalReceiptPlanRules() {}

    public static SeasonalReceiptPlanValidator defaultSeasonalReceiptPlanValidator() {
        return new SeasonalReceiptPlanValidator(
                new ArrayList<>(List.of(
                        new SeasonalReceiptPlanRequiredCostCenterRule("seasonal receipt plan needs a value"),
                        new SeasonalReceiptPlanTitleLengthRule(32),
                        new SeasonalReceiptPlanRequiredCodeRule("seasonal receipt plan needs a value"),
                        new SeasonalReceiptPlanRequiredLedgerCodeRule("seasonal receipt plan needs a value"),
                        new SeasonalReceiptPlanActiveGuardRule(3600),
                        new SeasonalReceiptPlanFxRateRangeRule(4.0, 3180.2))));
    }
}
