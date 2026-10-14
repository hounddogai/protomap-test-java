package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import java.util.ArrayList;
import java.util.List;

public record LiquidityTemplateCodeLengthRule(int maxLength) implements LiquidityTemplateRule {
    @Override
    public List<String> check(LiquidityTemplate item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
