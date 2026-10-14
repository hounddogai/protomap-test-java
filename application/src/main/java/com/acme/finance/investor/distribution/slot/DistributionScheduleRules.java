package com.acme.finance.investor.distribution.slot;

import java.util.ArrayList;
import java.util.List;

public final class DistributionScheduleRules {
    private DistributionScheduleRules() {}

    public static DistributionScheduleValidator defaultDistributionScheduleValidator() {
        return new DistributionScheduleValidator(
                new ArrayList<>(List.of(
                        new DistributionScheduleRequiredNameRule("distribution schedule needs an entry"),
                        new DistributionScheduleRequiredCodeRule("distribution schedule needs an entry"),
                        new DistributionScheduleCodePrefixRule("X"),
                        new DistributionScheduleRequiredCurrencyRule("distribution schedule needs an entry"),
                        new DistributionScheduleCurrencyLengthRule(1000))));
    }
}
