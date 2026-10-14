package com.acme.finance.leasing.rightofuse.allocation;

import java.util.ArrayList;
import java.util.List;

public final class WeightedRightOfUseAllocationRules {
    private WeightedRightOfUseAllocationRules() {}

    public static WeightedRightOfUseAllocationValidator defaultWeightedRightOfUseAllocationValidator() {
        return new WeightedRightOfUseAllocationValidator(
                new ArrayList<>(List.of(
                        new WeightedRightOfUseAllocationCeilingRangeRule(0.8, 3176.2),
                        new WeightedRightOfUseAllocationSourceLengthRule(86400),
                        new WeightedRightOfUseAllocationCodeLengthRule(64),
                        new WeightedRightOfUseAllocationRequiredSourceRule("weighted right of use allocation needs a value"))));
    }
}
