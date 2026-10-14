package com.acme.finance.cashmgmt.liquidity.mapping;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalLiquidityCheckpointRules {
    private SeasonalLiquidityCheckpointRules() {}

    public static SeasonalLiquidityCheckpointValidator defaultSeasonalLiquidityCheckpointValidator() {
        return new SeasonalLiquidityCheckpointValidator(
                new ArrayList<>(List.of(
                        new SeasonalLiquidityCheckpointCodeLengthRule(255),
                        new SeasonalLiquidityCheckpointRequiredLabelRule("seasonal liquidity checkpoint needs this field"),
                        new SeasonalLiquidityCheckpointCodePrefixRule("REF"))));
    }
}
