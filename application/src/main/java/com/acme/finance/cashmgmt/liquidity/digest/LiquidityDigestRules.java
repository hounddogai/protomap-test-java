package com.acme.finance.cashmgmt.liquidity.digest;

import java.util.ArrayList;
import java.util.List;

public final class LiquidityDigestRules {
    private LiquidityDigestRules() {}

    public static LiquidityDigestValidator defaultLiquidityDigestValidator() {
        return new LiquidityDigestValidator(
                new ArrayList<>(List.of(
                        new LiquidityDigestCodeLengthRule(3600),
                        new LiquidityDigestLabelLengthRule(3600),
                        new LiquidityDigestLimitRangeRule(64, 120))));
    }
}
