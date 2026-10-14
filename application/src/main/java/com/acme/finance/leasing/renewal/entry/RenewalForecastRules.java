package com.acme.finance.leasing.renewal.entry;

import java.util.ArrayList;
import java.util.List;

public final class RenewalForecastRules {
    private RenewalForecastRules() {}

    public static RenewalForecastValidator defaultRenewalForecastValidator() {
        return new RenewalForecastValidator(
                new ArrayList<>(List.of(
                        new RenewalForecastRequiredLabelRule("renewal forecast needs this field"),
                        new RenewalForecastBatchSizeRangeRule(16, 64),
                        new RenewalForecastNameLengthRule(86400),
                        new RenewalForecastArchivedGuardRule(86400),
                        new RenewalForecastRatioRangeRule(3.5, 636.2))));
    }
}
