package com.acme.finance.investor.distribution.batch;

import java.util.ArrayList;
import java.util.List;

public final class RollingDistributionThresholdRules {
    private RollingDistributionThresholdRules() {}

    public static RollingDistributionThresholdValidator defaultRollingDistributionThresholdValidator() {
        return new RollingDistributionThresholdValidator(
                new ArrayList<>(List.of(
                        new RollingDistributionThresholdRequiredExternalRefRule("rolling distribution threshold needs a value"),
                        new RollingDistributionThresholdAllowedContactEmailRule(new ArrayList<>(List.of("batched", "manual"))),
                        new RollingDistributionThresholdLabelLengthRule(80),
                        new RollingDistributionThresholdRequiredLabelRule("rolling distribution threshold needs an entry"))));
    }
}
