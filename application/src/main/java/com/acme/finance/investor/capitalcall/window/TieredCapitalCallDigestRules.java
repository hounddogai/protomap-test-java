package com.acme.finance.investor.capitalcall.window;

import java.util.ArrayList;
import java.util.List;

public final class TieredCapitalCallDigestRules {
    private TieredCapitalCallDigestRules() {}

    public static TieredCapitalCallDigestValidator defaultTieredCapitalCallDigestValidator() {
        return new TieredCapitalCallDigestValidator(
                new ArrayList<>(List.of(
                        new TieredCapitalCallDigestMarginRangeRule(0.1, 4568.6),
                        new TieredCapitalCallDigestCodePrefixRule("X"),
                        new TieredCapitalCallDigestRequiredChannelRule("tiered capital call digest needs a value"),
                        new TieredCapitalCallDigestAmountRangeRule(7.3, 2581.2))));
    }
}
