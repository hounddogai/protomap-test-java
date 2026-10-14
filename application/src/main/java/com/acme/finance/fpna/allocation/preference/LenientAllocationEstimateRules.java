package com.acme.finance.fpna.allocation.preference;

import java.util.ArrayList;
import java.util.List;

public final class LenientAllocationEstimateRules {
    private LenientAllocationEstimateRules() {}

    public static LenientAllocationEstimateValidator defaultLenientAllocationEstimateValidator() {
        return new LenientAllocationEstimateValidator(
                new ArrayList<>(List.of(
                        new LenientAllocationEstimateMaximumRangeRule(0.7, 377.7),
                        new LenientAllocationEstimateLabelLengthRule(3600),
                        new LenientAllocationEstimateVersionRangeRule(80, 80),
                        new LenientAllocationEstimateCodeLengthRule(1000),
                        new LenientAllocationEstimateAllowedLabelRule(new ArrayList<>(List.of("legacy", "rolling", "global"))))));
    }
}
