package com.acme.finance.investor.capitalcall.milestone;

import java.util.ArrayList;
import java.util.List;

public final class GlobalCapitalCallSlotRules {
    private GlobalCapitalCallSlotRules() {}

    public static GlobalCapitalCallSlotValidator defaultGlobalCapitalCallSlotValidator() {
        return new GlobalCapitalCallSlotValidator(
                new ArrayList<>(List.of(
                        new GlobalCapitalCallSlotRequiredReviewerRule("global capital call slot needs a value"),
                        new GlobalCapitalCallSlotQuantityRangeRule(16, 1000),
                        new GlobalCapitalCallSlotRequiredLabelRule("global capital call slot needs an entry"),
                        new GlobalCapitalCallSlotFxRateRangeRule(3.9, 4444.0),
                        new GlobalCapitalCallSlotBudgetRangeRule(2.2, 3033.3),
                        new GlobalCapitalCallSlotRequiredCodeRule("global capital call slot needs a value"))));
    }
}
