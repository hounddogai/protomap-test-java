package com.acme.finance.cashmgmt.liquidity.mapping;

import java.util.ArrayList;
import java.util.List;

public record SeasonalLiquidityCheckpointCodeLengthRule(int maxLength) implements SeasonalLiquidityCheckpointRule {
    @Override
    public List<String> check(SeasonalLiquidityCheckpoint item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
