package com.acme.finance.credit.limitbreach.batch;

import java.util.ArrayList;
import java.util.List;

public final class LimitBreachPreferenceRules {
    private LimitBreachPreferenceRules() {}

    public static LimitBreachPreferenceValidator defaultLimitBreachPreferenceValidator() {
        return new LimitBreachPreferenceValidator(
                new ArrayList<>(List.of(
                        new LimitBreachPreferenceRequiredCodeRule("limit breach preference needs a value"),
                        new LimitBreachPreferenceRequiredNameRule("limit breach preference needs this field"),
                        new LimitBreachPreferenceStartsAtRangeRule(3600, 86400),
                        new LimitBreachPreferenceRequiredChannelRule("limit breach preference needs a value"))));
    }
}
