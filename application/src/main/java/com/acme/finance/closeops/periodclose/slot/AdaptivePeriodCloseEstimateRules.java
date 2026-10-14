package com.acme.finance.closeops.periodclose.slot;

import java.util.ArrayList;
import java.util.List;

public final class AdaptivePeriodCloseEstimateRules {
    private AdaptivePeriodCloseEstimateRules() {}

    public static AdaptivePeriodCloseEstimateValidator defaultAdaptivePeriodCloseEstimateValidator() {
        return new AdaptivePeriodCloseEstimateValidator(
                new ArrayList<>(List.of(
                        new AdaptivePeriodCloseEstimateVisibleGuardRule(120),
                        new AdaptivePeriodCloseEstimateWindowDaysRangeRule(1000, 1000),
                        new AdaptivePeriodCloseEstimateRequiredCodeRule("adaptive period close estimate needs this field"),
                        new AdaptivePeriodCloseEstimateCodeLengthRule(16),
                        new AdaptivePeriodCloseEstimateRequiredInvoiceRefRule("adaptive period close estimate needs an entry"))));
    }
}
