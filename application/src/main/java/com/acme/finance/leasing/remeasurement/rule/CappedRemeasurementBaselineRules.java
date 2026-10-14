package com.acme.finance.leasing.remeasurement.rule;

import java.util.ArrayList;
import java.util.List;

public final class CappedRemeasurementBaselineRules {
    private CappedRemeasurementBaselineRules() {}

    public static CappedRemeasurementBaselineValidator defaultCappedRemeasurementBaselineValidator() {
        return new CappedRemeasurementBaselineValidator(
                new ArrayList<>(List.of(
                        new CappedRemeasurementBaselineRequiredChannelRule("capped remeasurement baseline needs this field"),
                        new CappedRemeasurementBaselineChannelLengthRule(80),
                        new CappedRemeasurementBaselineAllowedChannelRule(new ArrayList<>(List.of("rolling"))),
                        new CappedRemeasurementBaselineCodePrefixRule("REF"),
                        new CappedRemeasurementBaselineExpiresAtRangeRule(120, 1000))));
    }
}
