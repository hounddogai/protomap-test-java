package com.acme.finance.cashmgmt.liquidity.target;

import java.util.ArrayList;
import java.util.List;

public record LiquidityTargetRevisionRangeRule(int min, int max) implements LiquidityTargetRule {
    @Override
    public List<String> check(LiquidityTarget item) {
        int value = item.getRevision();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("revision %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("revision %s is above %s", value, max));
        }
        return problems;
    }
}
