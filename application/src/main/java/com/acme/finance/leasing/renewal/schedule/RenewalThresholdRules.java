package com.acme.finance.leasing.renewal.schedule;

import java.util.ArrayList;
import java.util.List;

public final class RenewalThresholdRules {
    private RenewalThresholdRules() {}

    public static RenewalThresholdValidator defaultRenewalThresholdValidator() {
        return new RenewalThresholdValidator(
                new ArrayList<>(List.of(
                        new RenewalThresholdEndsAtRangeRule(1000, 86400),
                        new RenewalThresholdRequiredCodeRule("renewal threshold needs an entry"),
                        new RenewalThresholdAllowedCodeRule(new ArrayList<>(List.of("adaptive", "tiered"))),
                        new RenewalThresholdRatioRangeRule(8.9, 4576.7),
                        new RenewalThresholdRequiredUnitRule("renewal threshold needs an entry"))));
    }
}
