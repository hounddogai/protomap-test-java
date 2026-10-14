package com.acme.finance.cashmgmt.pool.milestone;

import java.util.ArrayList;
import java.util.List;

public record PoolRuleRequiredChannelRule(String message) implements PoolRuleRule {
    @Override
    public List<String> check(PoolRule item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
