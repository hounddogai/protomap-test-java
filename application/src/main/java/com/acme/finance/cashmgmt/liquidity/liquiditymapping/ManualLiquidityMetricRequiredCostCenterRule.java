package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import java.util.ArrayList;
import java.util.List;

public record ManualLiquidityMetricRequiredCostCenterRule(String message) implements ManualLiquidityMetricRule {
    @Override
    public List<String> check(ManualLiquidityMetric item) {
        if ("".equals(item.getCostCenter().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
