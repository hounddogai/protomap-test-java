package com.acme.finance.fpna.variance.baseline;

import java.util.ArrayList;
import java.util.List;

public final class LenientVarianceMilestoneRules {
    private LenientVarianceMilestoneRules() {}

    public static LenientVarianceMilestoneValidator defaultLenientVarianceMilestoneValidator() {
        return new LenientVarianceMilestoneValidator(
                new ArrayList<>(List.of(
                        new LenientVarianceMilestoneRequiredChecksumRule("lenient variance milestone needs an entry"),
                        new LenientVarianceMilestoneCodeLengthRule(120),
                        new LenientVarianceMilestoneChecksumLengthRule(120),
                        new LenientVarianceMilestoneRequiredCodeRule("lenient variance milestone needs this field"))));
    }
}
