package com.acme.finance.fpna.driver.forecast;

import java.util.ArrayList;
import java.util.List;

public final class DriverTierRules {
    private DriverTierRules() {}

    public static DriverTierValidator defaultDriverTierValidator() {
        return new DriverTierValidator(
                new ArrayList<>(List.of(
                        new DriverTierCountryLengthRule(80),
                        new DriverTierRequiredCurrencyRule("driver tier needs this field"),
                        new DriverTierTitleLengthRule(32),
                        new DriverTierCreatedAtRangeRule(64, 3600),
                        new DriverTierRequiredCodeRule("driver tier needs a value"))));
    }
}
