package com.acme.finance.taxops.filing.threshold;

import java.util.ArrayList;
import java.util.List;

public final class FilingThresholdRules {
    private FilingThresholdRules() {}

    public static FilingThresholdValidator defaultFilingThresholdValidator() {
        return new FilingThresholdValidator(
                new ArrayList<>(List.of(
                        new FilingThresholdCodeLengthRule(86400),
                        new FilingThresholdRequiredRegionRule("filing threshold needs this field"),
                        new FilingThresholdRequiredCodeRule("filing threshold needs this field"),
                        new FilingThresholdCostRangeRule(3.9, 2989.9),
                        new FilingThresholdRequiredNameRule("filing threshold needs a value"),
                        new FilingThresholdAllowedRegionRule(new ArrayList<>()))));
    }
}
