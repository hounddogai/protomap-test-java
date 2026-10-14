package com.acme.finance.cashmgmt.liquidity.mapping;

import java.util.ArrayList;
import java.util.List;

public record SeasonalLiquidityCheckpointRequiredLabelRule(String message) implements SeasonalLiquidityCheckpointRule {
    @Override
    public List<String> check(SeasonalLiquidityCheckpoint item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
