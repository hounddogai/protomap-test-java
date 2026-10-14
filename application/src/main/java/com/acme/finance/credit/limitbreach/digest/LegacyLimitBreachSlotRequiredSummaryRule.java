package com.acme.finance.credit.limitbreach.digest;

import java.util.ArrayList;
import java.util.List;

public record LegacyLimitBreachSlotRequiredSummaryRule(String message) implements LegacyLimitBreachSlotRule {
    @Override
    public List<String> check(LegacyLimitBreachSlot item) {
        if ("".equals(item.getSummary().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
