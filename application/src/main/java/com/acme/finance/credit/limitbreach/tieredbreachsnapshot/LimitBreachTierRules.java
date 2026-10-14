package com.acme.finance.credit.limitbreach.tieredbreachsnapshot;

import java.util.ArrayList;
import java.util.List;

public final class LimitBreachTierRules {
    private LimitBreachTierRules() {}

    public static LimitBreachTierValidator defaultLimitBreachTierValidator() {
        return new LimitBreachTierValidator(
                new ArrayList<>(List.of(
                        new LimitBreachTierRequiredChecksumRule("limit breach tier needs this field"),
                        new LimitBreachTierNameLengthRule(64),
                        new LimitBreachTierRequiredNameRule("limit breach tier needs an entry"),
                        new LimitBreachTierExposureRangeRule(8.0, 4450.2))));
    }
}
