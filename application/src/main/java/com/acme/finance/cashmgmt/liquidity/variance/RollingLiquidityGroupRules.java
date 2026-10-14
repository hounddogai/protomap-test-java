package com.acme.finance.cashmgmt.liquidity.variance;

import java.util.ArrayList;
import java.util.List;

public final class RollingLiquidityGroupRules {
    private RollingLiquidityGroupRules() {}

    public static RollingLiquidityGroupValidator defaultRollingLiquidityGroupValidator() {
        return new RollingLiquidityGroupValidator(
                new ArrayList<>(List.of(
                        new RollingLiquidityGroupRequiredTitleRule("rolling liquidity group needs an entry"),
                        new RollingLiquidityGroupRequiredDescriptionRule("rolling liquidity group needs this field"),
                        new RollingLiquidityGroupCapacityRangeRule(120, 255),
                        new RollingLiquidityGroupDescriptionLengthRule(120))));
    }
}
