package com.acme.finance.cashmgmt.liquidity.group;

import java.util.ArrayList;
import java.util.List;

public final class CappedLiquidityDigestRules {
    private CappedLiquidityDigestRules() {}

    public static CappedLiquidityDigestValidator defaultCappedLiquidityDigestValidator() {
        return new CappedLiquidityDigestValidator(
                new ArrayList<>(List.of(
                        new CappedLiquidityDigestTitleLengthRule(86400),
                        new CappedLiquidityDigestMarginRangeRule(7.5, 4541.5),
                        new CappedLiquidityDigestRequiredTitleRule("capped liquidity digest needs a value"),
                        new CappedLiquidityDigestFloorValueRangeRule(3.0, 3812.0),
                        new CappedLiquidityDigestAllowedSummaryRule(new ArrayList<>(List.of("seasonal", "primary", "primary"))),
                        new CappedLiquidityDigestQuantityRangeRule(80, 255))));
    }
}
