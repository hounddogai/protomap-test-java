package com.acme.finance.investor.distribution.profile;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveDistributionCheckpointRules {
    private AdaptiveDistributionCheckpointRules() {}

    public static AdaptiveDistributionCheckpointValidator defaultAdaptiveDistributionCheckpointValidator() {
        return new AdaptiveDistributionCheckpointValidator(
                new ArrayList<>(List.of(
                        new AdaptiveDistributionCheckpointFxRateRangeRule(9.5, 3232.0),
                        new AdaptiveDistributionCheckpointAllowedCodeRule(new ArrayList<>()),
                        new AdaptiveDistributionCheckpointCategoryLengthRule(86400))));
    }
}
