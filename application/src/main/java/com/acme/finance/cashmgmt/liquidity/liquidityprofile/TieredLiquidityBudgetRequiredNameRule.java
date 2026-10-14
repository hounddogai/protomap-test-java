package com.acme.finance.cashmgmt.liquidity.liquidityprofile;

import java.util.ArrayList;
import java.util.List;

public record TieredLiquidityBudgetRequiredNameRule(String message) implements TieredLiquidityBudgetRule {
    @Override
    public List<String> check(TieredLiquidityBudget item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
