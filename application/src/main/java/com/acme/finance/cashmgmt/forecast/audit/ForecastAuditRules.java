package com.acme.finance.cashmgmt.forecast.audit;

import java.util.ArrayList;
import java.util.List;

public final class ForecastAuditRules {
    private ForecastAuditRules() {}

    public static ForecastAuditValidator defaultForecastAuditValidator() {
        return new ForecastAuditValidator(
                new ArrayList<>(List.of(
                        new ForecastAuditValueDateRangeRule(80, 86400),
                        new ForecastAuditAmountRangeRule(7.9, 3711.1),
                        new ForecastAuditAllowedReviewerRule(new ArrayList<>()),
                        new ForecastAuditCeilingRangeRule(2.8, 1006.1))));
    }
}
