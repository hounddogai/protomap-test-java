package com.acme.finance.cashmgmt.liquidity.group;

import java.util.ArrayList;
import java.util.List;

public final class LiquidityGroupRules {
    private LiquidityGroupRules() {}

    public static LiquidityGroupValidator defaultLiquidityGroupValidator() {
        return new LiquidityGroupValidator(
                new ArrayList<>(List.of(
                        new LiquidityGroupArchivedGuardRule(86400),
                        new LiquidityGroupRequiredTitleRule("liquidity group needs this field"),
                        new LiquidityGroupWeightRangeRule(4.7, 1049.1),
                        new LiquidityGroupRequiredCounterpartyRule("liquidity group needs a value"))));
    }
}
