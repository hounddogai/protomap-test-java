package com.acme.finance.closeops.accrual.tier;

import java.util.ArrayList;
import java.util.List;

public final class AccrualTierRules {
    private AccrualTierRules() {}

    public static AccrualTierValidator defaultAccrualTierValidator() {
        return new AccrualTierValidator(
                new ArrayList<>(List.of(
                        new AccrualTierTenorDaysRangeRule(80, 255),
                        new AccrualTierRequiredNameRule("accrual tier needs a value"),
                        new AccrualTierCodeLengthRule(1000))));
    }
}
