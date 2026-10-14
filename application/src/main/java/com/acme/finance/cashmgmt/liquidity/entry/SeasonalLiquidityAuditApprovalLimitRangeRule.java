package com.acme.finance.cashmgmt.liquidity.entry;

import java.util.ArrayList;
import java.util.List;

public record SeasonalLiquidityAuditApprovalLimitRangeRule(
        double min,
        double max) implements SeasonalLiquidityAuditRule {
    @Override
    public List<String> check(SeasonalLiquidityAudit item) {
        double value = item.getApprovalLimit();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("approval limit %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
