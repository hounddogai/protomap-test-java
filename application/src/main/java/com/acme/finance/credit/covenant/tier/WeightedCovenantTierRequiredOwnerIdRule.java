package com.acme.finance.credit.covenant.tier;

import java.util.ArrayList;
import java.util.List;

public record WeightedCovenantTierRequiredOwnerIdRule(String message) implements WeightedCovenantTierRule {
    @Override
    public List<String> check(WeightedCovenantTier item) {
        if ("".equals(item.getOwnerId().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
