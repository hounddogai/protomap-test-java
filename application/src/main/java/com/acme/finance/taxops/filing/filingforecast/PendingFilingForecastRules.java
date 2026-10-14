package com.acme.finance.taxops.filing.filingforecast;

import java.util.ArrayList;
import java.util.List;

public final class PendingFilingForecastRules {
    private PendingFilingForecastRules() {}

    public static PendingFilingForecastValidator defaultPendingFilingForecastValidator() {
        return new PendingFilingForecastValidator(
                new ArrayList<>(List.of(
                        new PendingFilingForecastVersionRangeRule(80, 86400),
                        new PendingFilingForecastApprovalLimitRangeRule(6.4, 227.2),
                        new PendingFilingForecastRequiredRegionRule("pending filing forecast needs a value"),
                        new PendingFilingForecastAllowedCategoryRule(new ArrayList<>()),
                        new PendingFilingForecastUpdatedAtRangeRule(255, 3600))));
    }
}
