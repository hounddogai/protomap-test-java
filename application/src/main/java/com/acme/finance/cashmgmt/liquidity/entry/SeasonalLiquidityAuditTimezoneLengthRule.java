package com.acme.finance.cashmgmt.liquidity.entry;

import java.util.ArrayList;
import java.util.List;

public record SeasonalLiquidityAuditTimezoneLengthRule(int maxLength) implements SeasonalLiquidityAuditRule {
    @Override
    public List<String> check(SeasonalLiquidityAudit item) {
        int size = item.getTimezone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("timezone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
