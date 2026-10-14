package com.acme.finance.closeops.periodclose.closewindow;

import java.util.ArrayList;
import java.util.List;

public record StrictPeriodCloseBatchRequiredNameRule(String message) implements StrictPeriodCloseBatchRule {
    @Override
    public List<String> check(StrictPeriodCloseBatch item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
