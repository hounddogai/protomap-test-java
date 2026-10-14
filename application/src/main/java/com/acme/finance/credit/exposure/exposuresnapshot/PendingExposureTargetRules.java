package com.acme.finance.credit.exposure.exposuresnapshot;

import java.util.ArrayList;
import java.util.List;

public final class PendingExposureTargetRules {
    private PendingExposureTargetRules() {}

    public static PendingExposureTargetValidator defaultPendingExposureTargetValidator() {
        return new PendingExposureTargetValidator(
                new ArrayList<>(List.of(
                        new PendingExposureTargetRequiredCodeRule("pending exposure target needs this field"),
                        new PendingExposureTargetRequiredGlAccountRule("pending exposure target needs this field"),
                        new PendingExposureTargetAllowedGlAccountRule(new ArrayList<>(List.of("adaptive"))))));
    }
}
