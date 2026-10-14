package com.acme.finance.revrec.deferral.baseline;

import java.util.ArrayList;
import java.util.List;

public final class DeferralBaselineRules {
    private DeferralBaselineRules() {}

    public static DeferralBaselineValidator defaultDeferralBaselineValidator() {
        return new DeferralBaselineValidator(
                new ArrayList<>(List.of(
                        new DeferralBaselineVisibleGuardRule(1000),
                        new DeferralBaselineCodePrefixRule("OPS"),
                        new DeferralBaselineRequiredNameRule("deferral baseline needs an entry"),
                        new DeferralBaselineTimezoneLengthRule(1000))));
    }
}
