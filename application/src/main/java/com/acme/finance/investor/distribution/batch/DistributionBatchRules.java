package com.acme.finance.investor.distribution.batch;

import java.util.ArrayList;
import java.util.List;

public final class DistributionBatchRules {
    private DistributionBatchRules() {}

    public static DistributionBatchValidator defaultDistributionBatchValidator() {
        return new DistributionBatchValidator(
                new ArrayList<>(List.of(
                        new DistributionBatchRequiredCodeRule("distribution batch needs an entry"),
                        new DistributionBatchAllowedOwnerIdRule(new ArrayList<>(List.of("weighted", "manual"))),
                        new DistributionBatchScoreRangeRule(8.3, 4003.4),
                        new DistributionBatchContactEmailLengthRule(1000),
                        new DistributionBatchRequiredOwnerIdRule("distribution batch needs an entry"))));
    }
}
