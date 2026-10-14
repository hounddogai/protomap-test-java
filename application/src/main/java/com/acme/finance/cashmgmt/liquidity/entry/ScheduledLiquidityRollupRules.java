package com.acme.finance.cashmgmt.liquidity.entry;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledLiquidityRollupRules {
    private ScheduledLiquidityRollupRules() {}

    public static ScheduledLiquidityRollupValidator defaultScheduledLiquidityRollupValidator() {
        return new ScheduledLiquidityRollupValidator(
                new ArrayList<>(List.of(
                        new ScheduledLiquidityRollupCodePrefixRule("X"),
                        new ScheduledLiquidityRollupAllowedLabelRule(new ArrayList<>(List.of("fallback", "global"))),
                        new ScheduledLiquidityRollupPrincipalRangeRule(7.8, 4655.8))));
    }
}
