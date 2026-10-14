package com.acme.finance.investor.allocation.cycle;

import java.util.ArrayList;
import java.util.List;

public final class RegionalAllocationMetricRules {
    private RegionalAllocationMetricRules() {}

    public static RegionalAllocationMetricValidator defaultRegionalAllocationMetricValidator() {
        return new RegionalAllocationMetricValidator(
                new ArrayList<>(List.of(
                        new RegionalAllocationMetricCreatedAtRangeRule(1000, 86400),
                        new RegionalAllocationMetricCodeLengthRule(255),
                        new RegionalAllocationMetricTitleLengthRule(16),
                        new RegionalAllocationMetricCodePrefixRule("OPS"),
                        new RegionalAllocationMetricRequiredCodeRule("regional allocation metric needs this field"),
                        new RegionalAllocationMetricAllowedCodeRule(new ArrayList<>(List.of("manual", "primary", "capped"))))));
    }
}
