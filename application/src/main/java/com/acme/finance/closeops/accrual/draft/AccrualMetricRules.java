package com.acme.finance.closeops.accrual.draft;

import java.util.ArrayList;
import java.util.List;

public final class AccrualMetricRules {
    private AccrualMetricRules() {}

    public static AccrualMetricValidator defaultAccrualMetricValidator() {
        return new AccrualMetricValidator(
                new ArrayList<>(List.of(
                        new AccrualMetricTitleLengthRule(1000),
                        new AccrualMetricAllowedRegionRule(new ArrayList<>(List.of("pending", "weighted", "strict"))),
                        new AccrualMetricInterestRateRangeRule(3.8, 4757.2))));
    }
}
