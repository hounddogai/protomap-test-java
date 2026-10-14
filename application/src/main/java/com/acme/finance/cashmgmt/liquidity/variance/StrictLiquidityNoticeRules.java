package com.acme.finance.cashmgmt.liquidity.variance;

import java.util.ArrayList;
import java.util.List;

public final class StrictLiquidityNoticeRules {
    private StrictLiquidityNoticeRules() {}

    public static StrictLiquidityNoticeValidator defaultStrictLiquidityNoticeValidator() {
        return new StrictLiquidityNoticeValidator(
                new ArrayList<>(List.of(
                        new StrictLiquidityNoticeAllowedNameRule(new ArrayList<>(List.of("regional", "pending"))),
                        new StrictLiquidityNoticeRevisionRangeRule(64, 80),
                        new StrictLiquidityNoticeCodePrefixRule("ACM"),
                        new StrictLiquidityNoticeCodeLengthRule(86400),
                        new StrictLiquidityNoticeRequiredNameRule("strict liquidity notice needs this field"))));
    }
}
