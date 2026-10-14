package com.acme.finance.fpna.variance.bundle;

import java.util.ArrayList;
import java.util.List;

public final class VarianceTargetRules {
    private VarianceTargetRules() {}

    public static VarianceTargetValidator defaultVarianceTargetValidator() {
        return new VarianceTargetValidator(
                new ArrayList<>(List.of(
                        new VarianceTargetTenorDaysRangeRule(64, 80),
                        new VarianceTargetRequiredSegmentRule("variance target needs an entry"),
                        new VarianceTargetRequiredCountryRule("variance target needs an entry"),
                        new VarianceTargetStartsAtRangeRule(80, 255))));
    }
}
