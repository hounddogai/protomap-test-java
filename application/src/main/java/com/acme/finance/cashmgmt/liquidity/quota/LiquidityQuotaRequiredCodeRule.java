package com.acme.finance.cashmgmt.liquidity.quota;

import java.util.ArrayList;
import java.util.List;

public record LiquidityQuotaRequiredCodeRule(String message) implements LiquidityQuotaRule {
    @Override
    public List<String> check(LiquidityQuota item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
