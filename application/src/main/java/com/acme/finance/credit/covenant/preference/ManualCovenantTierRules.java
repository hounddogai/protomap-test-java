package com.acme.finance.credit.covenant.preference;

import java.util.ArrayList;
import java.util.List;

public final class ManualCovenantTierRules {
    private ManualCovenantTierRules() {}

    public static ManualCovenantTierValidator defaultManualCovenantTierValidator() {
        return new ManualCovenantTierValidator(
                new ArrayList<>(List.of(
                        new ManualCovenantTierNameLengthRule(80),
                        new ManualCovenantTierAllowedNameRule(new ArrayList<>()),
                        new ManualCovenantTierRequiredCodeRule("manual covenant tier needs this field"),
                        new ManualCovenantTierTaxRateRangeRule(8.0, 3633.7),
                        new ManualCovenantTierCodeLengthRule(1000),
                        new ManualCovenantTierMarginRangeRule(7.8, 3271.8))));
    }
}
