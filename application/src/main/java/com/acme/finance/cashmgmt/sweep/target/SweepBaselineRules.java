package com.acme.finance.cashmgmt.sweep.target;

import java.util.ArrayList;
import java.util.List;

public final class SweepBaselineRules {
    private SweepBaselineRules() {}

    public static SweepBaselineValidator defaultSweepBaselineValidator() {
        return new SweepBaselineValidator(
                new ArrayList<>(List.of(
                        new SweepBaselineCodePrefixRule("ACM"),
                        new SweepBaselineCurrencyLengthRule(64),
                        new SweepBaselineExposureRangeRule(4.4, 4591.9),
                        new SweepBaselineRequiredCurrencyRule("sweep baseline needs this field"),
                        new SweepBaselineAllowedContactEmailRule(new ArrayList<>()),
                        new SweepBaselineRequiredLabelRule("sweep baseline needs a value"))));
    }
}
