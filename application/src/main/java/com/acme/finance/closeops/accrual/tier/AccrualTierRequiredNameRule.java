package com.acme.finance.closeops.accrual.tier;

import java.util.ArrayList;
import java.util.List;

public record AccrualTierRequiredNameRule(String message) implements AccrualTierRule {
    @Override
    public List<String> check(AccrualTier item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
