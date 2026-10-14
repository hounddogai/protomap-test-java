package com.acme.finance.regreport.filing.filingcheckpoint;

import java.util.ArrayList;
import java.util.List;

public final class FilingBaselineRules {
    private FilingBaselineRules() {}

    public static FilingBaselineValidator defaultFilingBaselineValidator() {
        return new FilingBaselineValidator(
                new ArrayList<>(List.of(
                        new FilingBaselineCodeLengthRule(16),
                        new FilingBaselineUnitLengthRule(32),
                        new FilingBaselineQuantityRangeRule(16, 64),
                        new FilingBaselineExposureRangeRule(6.2, 3860.4),
                        new FilingBaselineRequiredCodeRule("filing baseline needs this field"),
                        new FilingBaselineAllowedUnitRule(new ArrayList<>(List.of("primary", "regional", "tiered"))))));
    }
}
