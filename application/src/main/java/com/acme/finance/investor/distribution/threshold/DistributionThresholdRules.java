package com.acme.finance.investor.distribution.threshold;

import java.util.ArrayList;
import java.util.List;

public final class DistributionThresholdRules {
    private DistributionThresholdRules() {}

    public static DistributionThresholdValidator defaultDistributionThresholdValidator() {
        return new DistributionThresholdValidator(
                new ArrayList<>(List.of(
                        new DistributionThresholdRequiredEntityCodeRule("distribution threshold needs a value"),
                        new DistributionThresholdAllowedCodeRule(new ArrayList<>(List.of("adaptive", "legacy"))),
                        new DistributionThresholdRequiredCurrencyRule("distribution threshold needs this field"),
                        new DistributionThresholdFloorValueRangeRule(0.5, 729.1))));
    }
}
