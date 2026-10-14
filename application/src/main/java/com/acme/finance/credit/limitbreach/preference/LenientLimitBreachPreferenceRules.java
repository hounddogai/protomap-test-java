package com.acme.finance.credit.limitbreach.preference;

import java.util.ArrayList;
import java.util.List;

public final class LenientLimitBreachPreferenceRules {
    private LenientLimitBreachPreferenceRules() {}

    public static LenientLimitBreachPreferenceValidator defaultLenientLimitBreachPreferenceValidator() {
        return new LenientLimitBreachPreferenceValidator(
                new ArrayList<>(List.of(
                        new LenientLimitBreachPreferenceRequiredReviewerRule("lenient limit breach preference needs a value"),
                        new LenientLimitBreachPreferenceRequiredLabelRule("lenient limit breach preference needs this field"),
                        new LenientLimitBreachPreferenceCodePrefixRule("OPS"),
                        new LenientLimitBreachPreferenceCapacityRangeRule(16, 120),
                        new LenientLimitBreachPreferenceLabelLengthRule(1000))));
    }
}
