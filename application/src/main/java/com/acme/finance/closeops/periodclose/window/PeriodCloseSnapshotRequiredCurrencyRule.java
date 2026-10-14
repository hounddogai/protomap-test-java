package com.acme.finance.closeops.periodclose.window;

import java.util.ArrayList;
import java.util.List;

public record PeriodCloseSnapshotRequiredCurrencyRule(String message) implements PeriodCloseSnapshotRule {
    @Override
    public List<String> check(PeriodCloseSnapshot item) {
        if ("".equals(item.getCurrency().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
