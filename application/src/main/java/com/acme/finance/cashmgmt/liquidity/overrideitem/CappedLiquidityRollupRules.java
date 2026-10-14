package com.acme.finance.cashmgmt.liquidity.overrideitem;

import java.util.ArrayList;
import java.util.List;

public final class CappedLiquidityRollupRules {
    private CappedLiquidityRollupRules() {}

    public static CappedLiquidityRollupValidator defaultCappedLiquidityRollupValidator() {
        return new CappedLiquidityRollupValidator(
                new ArrayList<>(List.of(
                        new CappedLiquidityRollupApprovalLimitRangeRule(0.7, 3965.5),
                        new CappedLiquidityRollupRequiredLabelRule("capped liquidity rollup needs this field"),
                        new CappedLiquidityRollupFloorValueRangeRule(2.6, 3720.3))));
    }
}
