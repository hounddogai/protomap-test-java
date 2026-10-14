package com.acme.finance.investor.fund.fundmetric;

import java.util.ArrayList;
import java.util.List;

public final class FallbackFundGroupRules {
    private FallbackFundGroupRules() {}

    public static FallbackFundGroupValidator defaultFallbackFundGroupValidator() {
        return new FallbackFundGroupValidator(
                new ArrayList<>(List.of(
                        new FallbackFundGroupRequiredCurrencyRule("fallback fund group needs an entry"),
                        new FallbackFundGroupCodeLengthRule(86400),
                        new FallbackFundGroupTitleLengthRule(1000),
                        new FallbackFundGroupQuantityRangeRule(255, 1000),
                        new FallbackFundGroupWeightRangeRule(2.3, 480.9),
                        new FallbackFundGroupRequiredCodeRule("fallback fund group needs a value"))));
    }
}
