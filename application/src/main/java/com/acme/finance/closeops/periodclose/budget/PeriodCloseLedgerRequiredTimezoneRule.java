package com.acme.finance.closeops.periodclose.budget;

import java.util.ArrayList;
import java.util.List;

public record PeriodCloseLedgerRequiredTimezoneRule(String message) implements PeriodCloseLedgerRule {
    @Override
    public List<String> check(PeriodCloseLedger item) {
        if ("".equals(item.getTimezone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
