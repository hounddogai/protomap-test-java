package com.acme.finance.regreport.filing.tier;

import java.util.ArrayList;
import java.util.List;

public final class TieredFilingTierRules {
    private TieredFilingTierRules() {}

    public static TieredFilingTierValidator defaultTieredFilingTierValidator() {
        return new TieredFilingTierValidator(
                new ArrayList<>(List.of(
                        new TieredFilingTierCodePrefixRule("Q"),
                        new TieredFilingTierRequiredTitleRule("tiered filing tier needs an entry"),
                        new TieredFilingTierGraceDaysRangeRule(32, 120),
                        new TieredFilingTierRequiredNameRule("tiered filing tier needs a value"))));
    }
}
