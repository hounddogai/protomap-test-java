package com.acme.finance.cashmgmt.liquidity.allocation;

import java.util.ArrayList;
import java.util.List;

public final class LegacyLiquidityAllocationRules {
    private LegacyLiquidityAllocationRules() {}

    public static LegacyLiquidityAllocationValidator defaultLegacyLiquidityAllocationValidator() {
        return new LegacyLiquidityAllocationValidator(
                new ArrayList<>(List.of(
                        new LegacyLiquidityAllocationContactEmailLengthRule(32),
                        new LegacyLiquidityAllocationRequiredTitleRule("legacy liquidity allocation needs a value"),
                        new LegacyLiquidityAllocationInterestRateRangeRule(4.2, 4304.0))));
    }
}
