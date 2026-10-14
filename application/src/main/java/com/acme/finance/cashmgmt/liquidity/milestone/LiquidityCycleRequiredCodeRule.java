package com.acme.finance.cashmgmt.liquidity.milestone;

import java.util.ArrayList;
import java.util.List;

public record LiquidityCycleRequiredCodeRule(String message) implements LiquidityCycleRule {
    @Override
    public List<String> check(LiquidityCycle item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
