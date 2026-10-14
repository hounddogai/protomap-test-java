package com.acme.finance.fpna.driver.rule;

import java.util.ArrayList;
import java.util.List;

public final class TieredDriverBaselineRules {
    private TieredDriverBaselineRules() {}

    public static TieredDriverBaselineValidator defaultTieredDriverBaselineValidator() {
        return new TieredDriverBaselineValidator(
                new ArrayList<>(List.of(
                        new TieredDriverBaselineRequiredSummaryRule("tiered driver baseline needs an entry"),
                        new TieredDriverBaselineCodeLengthRule(32),
                        new TieredDriverBaselineDurationMinutesRangeRule(16, 32))));
    }
}
