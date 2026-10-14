package com.acme.finance.cashmgmt.pool.poolbudget;

import java.util.ArrayList;
import java.util.List;

public record FallbackPoolPolicyRequiredTitleRule(String message) implements FallbackPoolPolicyRule {
    @Override
    public List<String> check(FallbackPoolPolicy item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
