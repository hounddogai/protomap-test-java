package com.acme.finance.taxops.filing.entry;

import java.util.ArrayList;
import java.util.List;

public final class DefaultFilingVarianceRules {
    private DefaultFilingVarianceRules() {}

    public static DefaultFilingVarianceValidator defaultDefaultFilingVarianceValidator() {
        return new DefaultFilingVarianceValidator(
                new ArrayList<>(List.of(
                        new DefaultFilingVarianceScoreRangeRule(4.4, 4261.7),
                        new DefaultFilingVarianceCountryLengthRule(86400),
                        new DefaultFilingVarianceCodePrefixRule("X"),
                        new DefaultFilingVarianceExposureRangeRule(9.0, 1732.8))));
    }
}
