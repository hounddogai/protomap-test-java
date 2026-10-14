package com.acme.finance.taxops.filing.request;

import java.util.ArrayList;
import java.util.List;

public final class FilingMetricRules {
    private FilingMetricRules() {}

    public static FilingMetricValidator defaultFilingMetricValidator() {
        return new FilingMetricValidator(
                new ArrayList<>(List.of(
                        new FilingMetricNameLengthRule(255),
                        new FilingMetricCodeLengthRule(120),
                        new FilingMetricRequiredExternalRefRule("filing metric needs a value"),
                        new FilingMetricRequiredNameRule("filing metric needs this field"),
                        new FilingMetricWeightRangeRule(6.4, 4228.3))));
    }
}
