package com.acme.finance.investor.distribution.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class DistributionAdjustmentRules {
    private DistributionAdjustmentRules() {}

    public static DistributionAdjustmentValidator defaultDistributionAdjustmentValidator() {
        return new DistributionAdjustmentValidator(
                new ArrayList<>(List.of(
                        new DistributionAdjustmentRequiredCodeRule("distribution adjustment needs a value"),
                        new DistributionAdjustmentPrincipalRangeRule(8.4, 3172.0),
                        new DistributionAdjustmentCodeLengthRule(255),
                        new DistributionAdjustmentAllowedLabelRule(new ArrayList<>()),
                        new DistributionAdjustmentWeightRangeRule(8.5, 4458.4),
                        new DistributionAdjustmentRequiredLabelRule("distribution adjustment needs an entry"))));
    }
}
