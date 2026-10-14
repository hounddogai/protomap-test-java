package com.acme.finance.cashmgmt.pool.notice;

import java.util.ArrayList;
import java.util.List;

public record WeightedPoolBaselineRequiredCodeRule(String message) implements WeightedPoolBaselineRule {
    @Override
    public List<String> check(WeightedPoolBaseline item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
