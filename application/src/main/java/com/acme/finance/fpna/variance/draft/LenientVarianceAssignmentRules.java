package com.acme.finance.fpna.variance.draft;

import java.util.ArrayList;
import java.util.List;

public final class LenientVarianceAssignmentRules {
    private LenientVarianceAssignmentRules() {}

    public static LenientVarianceAssignmentValidator defaultLenientVarianceAssignmentValidator() {
        return new LenientVarianceAssignmentValidator(
                new ArrayList<>(List.of(
                        new LenientVarianceAssignmentRequiredLocaleRule("lenient variance assignment needs a value"),
                        new LenientVarianceAssignmentRequiredCodeRule("lenient variance assignment needs this field"),
                        new LenientVarianceAssignmentThresholdRangeRule(0.6, 3458.2),
                        new LenientVarianceAssignmentContactEmailLengthRule(1000))));
    }
}
