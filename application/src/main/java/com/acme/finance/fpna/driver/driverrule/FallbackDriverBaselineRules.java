package com.acme.finance.fpna.driver.driverrule;

import java.util.ArrayList;
import java.util.List;

public final class FallbackDriverBaselineRules {
    private FallbackDriverBaselineRules() {}

    public static FallbackDriverBaselineValidator defaultFallbackDriverBaselineValidator() {
        return new FallbackDriverBaselineValidator(
                new ArrayList<>(List.of(
                        new FallbackDriverBaselineContactEmailLengthRule(1000),
                        new FallbackDriverBaselineCodeLengthRule(86400),
                        new FallbackDriverBaselinePriorityRangeRule(16, 255))));
    }
}
