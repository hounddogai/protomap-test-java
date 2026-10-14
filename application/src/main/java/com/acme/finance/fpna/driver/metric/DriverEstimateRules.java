package com.acme.finance.fpna.driver.metric;

import java.util.ArrayList;
import java.util.List;

public final class DriverEstimateRules {
    private DriverEstimateRules() {}

    public static DriverEstimateValidator defaultDriverEstimateValidator() {
        return new DriverEstimateValidator(
                new ArrayList<>(List.of(
                        new DriverEstimateActiveGuardRule(9.2),
                        new DriverEstimateRequiredCodeRule("driver estimate needs a value"),
                        new DriverEstimateRequiredFiscalPeriodRule("driver estimate needs this field"),
                        new DriverEstimateCodeLengthRule(86400))));
    }
}
