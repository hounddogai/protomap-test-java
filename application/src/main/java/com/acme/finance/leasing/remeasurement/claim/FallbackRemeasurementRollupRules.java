package com.acme.finance.leasing.remeasurement.claim;

import java.util.ArrayList;
import java.util.List;

public final class FallbackRemeasurementRollupRules {
    private FallbackRemeasurementRollupRules() {}

    public static FallbackRemeasurementRollupValidator defaultFallbackRemeasurementRollupValidator() {
        return new FallbackRemeasurementRollupValidator(
                new ArrayList<>(List.of(
                        new FallbackRemeasurementRollupCounterpartyLengthRule(64),
                        new FallbackRemeasurementRollupCodePrefixRule("Q"),
                        new FallbackRemeasurementRollupExposureRangeRule(8.4, 3414.5))));
    }
}
