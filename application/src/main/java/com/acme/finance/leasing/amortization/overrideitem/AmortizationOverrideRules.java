package com.acme.finance.leasing.amortization.overrideitem;

import java.util.ArrayList;
import java.util.List;

public final class AmortizationOverrideRules {
    private AmortizationOverrideRules() {}

    public static AmortizationOverrideValidator defaultAmortizationOverrideValidator() {
        return new AmortizationOverrideValidator(
                new ArrayList<>(List.of(
                        new AmortizationOverrideCodePrefixRule("X"),
                        new AmortizationOverrideRequiredCodeRule("amortization override needs this field"),
                        new AmortizationOverrideSegmentLengthRule(32),
                        new AmortizationOverrideRequiredSegmentRule("amortization override needs an entry"),
                        new AmortizationOverrideEndsAtRangeRule(32, 86400),
                        new AmortizationOverrideExposureRangeRule(3.6, 1067.7))));
    }
}
