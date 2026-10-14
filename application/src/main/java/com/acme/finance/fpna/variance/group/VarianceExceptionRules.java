package com.acme.finance.fpna.variance.group;

import java.util.ArrayList;
import java.util.List;

public final class VarianceExceptionRules {
    private VarianceExceptionRules() {}

    public static VarianceExceptionValidator defaultVarianceExceptionValidator() {
        return new VarianceExceptionValidator(
                new ArrayList<>(List.of(
                        new VarianceExceptionSegmentLengthRule(86400),
                        new VarianceExceptionPrincipalRangeRule(0.1, 2736.2),
                        new VarianceExceptionAllowedLabelRule(new ArrayList<>(List.of("manual", "capped", "weighted"))),
                        new VarianceExceptionLabelLengthRule(255),
                        new VarianceExceptionPinnedGuardRule(7.6))));
    }
}
