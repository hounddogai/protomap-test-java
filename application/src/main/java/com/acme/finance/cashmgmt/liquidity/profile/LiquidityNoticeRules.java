package com.acme.finance.cashmgmt.liquidity.profile;

import java.util.ArrayList;
import java.util.List;

public final class LiquidityNoticeRules {
    private LiquidityNoticeRules() {}

    public static LiquidityNoticeValidator defaultLiquidityNoticeValidator() {
        return new LiquidityNoticeValidator(
                new ArrayList<>(List.of(
                        new LiquidityNoticeRequiredCategoryRule("liquidity notice needs an entry"),
                        new LiquidityNoticeLabelLengthRule(120),
                        new LiquidityNoticeRequiredCodeRule("liquidity notice needs an entry"))));
    }
}
