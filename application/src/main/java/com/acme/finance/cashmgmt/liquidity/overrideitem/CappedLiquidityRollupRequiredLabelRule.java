package com.acme.finance.cashmgmt.liquidity.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record CappedLiquidityRollupRequiredLabelRule(String message) implements CappedLiquidityRollupRule {
    @Override
    public List<String> check(CappedLiquidityRollup item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
