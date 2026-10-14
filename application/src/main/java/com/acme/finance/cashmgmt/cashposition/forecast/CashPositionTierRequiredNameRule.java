package com.acme.finance.cashmgmt.cashposition.forecast;

import java.util.ArrayList;
import java.util.List;

public record CashPositionTierRequiredNameRule(String message) implements CashPositionTierRule {
    @Override
    public List<String> check(CashPositionTier item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
