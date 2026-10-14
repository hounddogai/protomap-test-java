package com.acme.finance.cashmgmt.liquidity.request;

import java.util.ArrayList;
import java.util.List;

public record LiquidityRollupTagsLimitRule(int maxCount, List<String> banned) implements LiquidityRollupRule {
    @Override
    public List<String> check(LiquidityRollup item) {
        List<String> problems = new ArrayList<>();
        if (item.getTags().size() > maxCount) {
            problems.add(String.format("has %s tags, at most %s allowed", item.getTags().size(), maxCount));
        }
        for (String tag : item.getTags()) {
            if (banned.contains(tag)) {
                problems.add(String.format("tag %s is not allowed", tag));
            }
        }
        return problems;
    }
}
