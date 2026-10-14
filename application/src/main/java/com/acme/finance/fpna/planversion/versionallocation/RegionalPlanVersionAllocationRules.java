package com.acme.finance.fpna.planversion.versionallocation;

import java.util.ArrayList;
import java.util.List;

public final class RegionalPlanVersionAllocationRules {
    private RegionalPlanVersionAllocationRules() {}

    public static RegionalPlanVersionAllocationValidator defaultRegionalPlanVersionAllocationValidator() {
        return new RegionalPlanVersionAllocationValidator(
                new ArrayList<>(List.of(
                        new RegionalPlanVersionAllocationPriorityRangeRule(64, 86400),
                        new RegionalPlanVersionAllocationRequiredTimezoneRule(
                                "regional plan version allocation needs this field"),
                        new RegionalPlanVersionAllocationCodeLengthRule(86400),
                        new RegionalPlanVersionAllocationAttemptsRangeRule(64, 1000),
                        new RegionalPlanVersionAllocationWeightRangeRule(1.7, 2694.4))));
    }
}
