package com.acme.finance.investor.capitalcall.budget;

import java.util.ArrayList;
import java.util.List;

public final class CapitalCallDigestRules {
    private CapitalCallDigestRules() {}

    public static CapitalCallDigestValidator defaultCapitalCallDigestValidator() {
        return new CapitalCallDigestValidator(
                new ArrayList<>(List.of(
                        new CapitalCallDigestRegionLengthRule(32),
                        new CapitalCallDigestLabelLengthRule(120),
                        new CapitalCallDigestTaxRateRangeRule(10.0, 3099.2))));
    }
}
