package com.acme.finance.leasing.remeasurement.plan;

import java.util.ArrayList;
import java.util.List;

public final class FallbackRemeasurementSnapshotRules {
    private FallbackRemeasurementSnapshotRules() {}

    public static FallbackRemeasurementSnapshotValidator defaultFallbackRemeasurementSnapshotValidator() {
        return new FallbackRemeasurementSnapshotValidator(
                new ArrayList<>(List.of(
                        new FallbackRemeasurementSnapshotCodePrefixRule("OPS"),
                        new FallbackRemeasurementSnapshotRequiredCounterpartyRule(
                                "fallback remeasurement snapshot needs this field"),
                        new FallbackRemeasurementSnapshotCodeLengthRule(86400),
                        new FallbackRemeasurementSnapshotCountryLengthRule(3600),
                        new FallbackRemeasurementSnapshotRequiredCountryRule("fallback remeasurement snapshot needs an entry"),
                        new FallbackRemeasurementSnapshotTenorDaysRangeRule(80, 86400))));
    }
}
