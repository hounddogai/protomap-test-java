package com.acme.finance.investor.capitalcall.calltier;

import java.util.ArrayList;
import java.util.List;

public final class CappedCapitalCallTierRules {
    private CappedCapitalCallTierRules() {}

    public static CappedCapitalCallTierValidator defaultCappedCapitalCallTierValidator() {
        return new CappedCapitalCallTierValidator(
                new ArrayList<>(List.of(
                        new CappedCapitalCallTierRequiredNameRule("capped capital call tier needs this field"),
                        new CappedCapitalCallTierAllowedCountryRule(new ArrayList<>(List.of("batched", "rolling"))),
                        new CappedCapitalCallTierExpiresAtRangeRule(120, 120),
                        new CappedCapitalCallTierNameLengthRule(120),
                        new CappedCapitalCallTierDiscountRangeRule(4.7, 4695.7),
                        new CappedCapitalCallTierRequiredTimezoneRule("capped capital call tier needs a value"))));
    }
}
