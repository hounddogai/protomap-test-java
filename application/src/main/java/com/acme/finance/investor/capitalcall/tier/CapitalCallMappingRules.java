package com.acme.finance.investor.capitalcall.tier;

import java.util.ArrayList;
import java.util.List;

public final class CapitalCallMappingRules {
    private CapitalCallMappingRules() {}

    public static CapitalCallMappingValidator defaultCapitalCallMappingValidator() {
        return new CapitalCallMappingValidator(
                new ArrayList<>(List.of(
                        new CapitalCallMappingDiscountRangeRule(1.8, 2459.1),
                        new CapitalCallMappingTitleLengthRule(64),
                        new CapitalCallMappingPrincipalRangeRule(4.4, 3107.8),
                        new CapitalCallMappingCodePrefixRule("ACM"),
                        new CapitalCallMappingArchivedGuardRule(3.9),
                        new CapitalCallMappingWeightRangeRule(9.6, 4366.5))));
    }
}
