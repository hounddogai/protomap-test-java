package com.acme.finance.leasing.remeasurement.mapping;

import java.util.ArrayList;
import java.util.List;

public final class FallbackRemeasurementDigestRules {
    private FallbackRemeasurementDigestRules() {}

    public static FallbackRemeasurementDigestValidator defaultFallbackRemeasurementDigestValidator() {
        return new FallbackRemeasurementDigestValidator(
                new ArrayList<>(List.of(
                        new FallbackRemeasurementDigestCountryLengthRule(3600),
                        new FallbackRemeasurementDigestCeilingRangeRule(10.0, 3349.9),
                        new FallbackRemeasurementDigestAllowedCodeRule(new ArrayList<>(List.of("legacy", "pending"))),
                        new FallbackRemeasurementDigestInterestRateRangeRule(4.6, 1318.6),
                        new FallbackRemeasurementDigestCodePrefixRule("X"))));
    }
}
