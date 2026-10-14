package com.acme.finance.cashmgmt.pool.rule;

import java.util.ArrayList;
import java.util.List;

public record GlobalPoolTierRequiredCounterpartyRule(String message) implements GlobalPoolTierRule {
    @Override
    public List<String> check(GlobalPoolTier item) {
        if ("".equals(item.getCounterparty().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
