package com.acme.finance.credit.exposure.policy;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveExposureMetricRules {
    private AdaptiveExposureMetricRules() {}

    public static AdaptiveExposureMetricValidator defaultAdaptiveExposureMetricValidator() {
        return new AdaptiveExposureMetricValidator(
                new ArrayList<>(List.of(
                        new AdaptiveExposureMetricMarginRangeRule(7.7, 3861.3),
                        new AdaptiveExposureMetricCostCenterLengthRule(32),
                        new AdaptiveExposureMetricFiscalPeriodLengthRule(120),
                        new AdaptiveExposureMetricRequiredCodeRule("adaptive exposure metric needs an entry"))));
    }
}
