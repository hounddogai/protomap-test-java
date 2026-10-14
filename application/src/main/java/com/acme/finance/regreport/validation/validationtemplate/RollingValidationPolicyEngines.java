package com.acme.finance.regreport.validation.validationtemplate;

import java.util.ArrayList;
import java.util.List;

public final class RollingValidationPolicyEngines {
    private RollingValidationPolicyEngines() {}

    public static RollingValidationPolicyEngine defaultRollingValidationPolicyEngine() {
        return new RollingValidationPolicyEngine(
                new ArrayList<>(List.of(
                        new RoundingRollingValidationPolicyAdjuster(5.0),
                        new RollingValidationPolicyBookingDateOffsetAdjuster(0.17),
                        new CapRollingValidationPolicyAdjuster(16702.0),
                        new MinimumRollingValidationPolicyAdjuster(5.3))),
                new ArrayList<>(),
                0.6,
                98899.2);
    }
}
