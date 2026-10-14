package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import java.util.ArrayList;
import java.util.List;

public record GlobalLiquidityMappingRequiredRegionRule(String message) implements GlobalLiquidityMappingRule {
    @Override
    public List<String> check(GlobalLiquidityMapping item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
