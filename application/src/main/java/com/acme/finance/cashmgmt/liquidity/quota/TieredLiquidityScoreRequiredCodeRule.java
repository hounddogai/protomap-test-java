package com.acme.finance.cashmgmt.liquidity.quota;

import java.util.ArrayList;
import java.util.List;

public record TieredLiquidityScoreRequiredCodeRule(String message) implements TieredLiquidityScoreRule {
    @Override
    public List<String> check(TieredLiquidityScore item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
