package com.acme.finance.fpna.variance.metric;

import java.util.ArrayList;
import java.util.List;

public final class VarianceAllocationRules {
    private VarianceAllocationRules() {}

    public static VarianceAllocationValidator defaultVarianceAllocationValidator() {
        return new VarianceAllocationValidator(
                new ArrayList<>(List.of(
                        new VarianceAllocationCountryLengthRule(3600),
                        new VarianceAllocationNameLengthRule(86400),
                        new VarianceAllocationAllowedCountryRule(new ArrayList<>(List.of("seasonal", "lenient"))),
                        new VarianceAllocationRequiredSegmentRule("variance allocation needs a value"),
                        new VarianceAllocationCodePrefixRule("X"),
                        new VarianceAllocationRequiredCountryRule("variance allocation needs a value"))));
    }
}
