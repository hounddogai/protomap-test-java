package com.acme.finance.credit.limitbreach.digest;

import java.util.ArrayList;
import java.util.List;

public record LegacyLimitBreachSlotSummaryLengthRule(int maxLength) implements LegacyLimitBreachSlotRule {
    @Override
    public List<String> check(LegacyLimitBreachSlot item) {
        int size = item.getSummary().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("summary is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
