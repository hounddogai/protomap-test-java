package com.acme.finance.cashmgmt.cashposition.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record CashPositionOverrideRequiredSummaryRule(String message) implements CashPositionOverrideRule {
    @Override
    public List<String> check(CashPositionOverride item) {
        if ("".equals(item.getSummary().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
