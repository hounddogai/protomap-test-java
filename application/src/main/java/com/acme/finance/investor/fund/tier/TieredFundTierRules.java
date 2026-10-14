package com.acme.finance.investor.fund.tier;

import java.util.ArrayList;
import java.util.List;

public final class TieredFundTierRules {
    private TieredFundTierRules() {}

    public static TieredFundTierValidator defaultTieredFundTierValidator() {
        return new TieredFundTierValidator(
                new ArrayList<>(List.of(
                        new TieredFundTierActiveGuardRule(8.8),
                        new TieredFundTierRequiredCodeRule("tiered fund tier needs a value"),
                        new TieredFundTierCodeLengthRule(120),
                        new TieredFundTierMinimumRangeRule(4.2, 1249.5),
                        new TieredFundTierFiscalPeriodLengthRule(255))));
    }
}
