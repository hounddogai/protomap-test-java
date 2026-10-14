package com.acme.finance.fpna.driver.metric;

import java.util.ArrayList;
import java.util.List;

public final class DriverTargetRules {
    private DriverTargetRules() {}

    public static DriverTargetValidator defaultDriverTargetValidator() {
        return new DriverTargetValidator(
                new ArrayList<>(List.of(
                        new DriverTargetRegionLengthRule(80),
                        new DriverTargetCodePrefixRule("ACM"),
                        new DriverTargetRequiredCodeRule("driver target needs a value"),
                        new DriverTargetAllowedRegionRule(new ArrayList<>(List.of("lenient"))),
                        new DriverTargetRequiredNameRule("driver target needs this field"),
                        new DriverTargetLabelLengthRule(64))));
    }
}
