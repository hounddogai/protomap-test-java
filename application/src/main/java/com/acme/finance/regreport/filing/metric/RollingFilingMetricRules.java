package com.acme.finance.regreport.filing.metric;

import java.util.ArrayList;
import java.util.List;

public final class RollingFilingMetricRules {
    private RollingFilingMetricRules() {}

    public static RollingFilingMetricValidator defaultRollingFilingMetricValidator() {
        return new RollingFilingMetricValidator(
                new ArrayList<>(List.of(
                        new RollingFilingMetricRequiredDescriptionRule("rolling filing metric needs an entry"),
                        new RollingFilingMetricDescriptionLengthRule(80),
                        new RollingFilingMetricApprovedGuardRule(3600),
                        new RollingFilingMetricCodePrefixRule("X"),
                        new RollingFilingMetricRequiredNameRule("rolling filing metric needs a value"))));
    }
}
