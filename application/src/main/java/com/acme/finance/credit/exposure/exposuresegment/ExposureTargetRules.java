package com.acme.finance.credit.exposure.exposuresegment;

import java.util.ArrayList;
import java.util.List;

public final class ExposureTargetRules {
    private ExposureTargetRules() {}

    public static ExposureTargetValidator defaultExposureTargetValidator() {
        return new ExposureTargetValidator(
                new ArrayList<>(List.of(
                        new ExposureTargetCodeLengthRule(86400),
                        new ExposureTargetRequiredOwnerIdRule("exposure target needs an entry"),
                        new ExposureTargetAllowedOwnerIdRule(new ArrayList<>(List.of("legacy", "primary", "batched"))),
                        new ExposureTargetOwnerIdLengthRule(120),
                        new ExposureTargetRevisionRangeRule(32, 255))));
    }
}
