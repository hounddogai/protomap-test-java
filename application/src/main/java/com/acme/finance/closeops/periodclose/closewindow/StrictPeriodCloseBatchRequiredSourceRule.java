package com.acme.finance.closeops.periodclose.closewindow;

import java.util.ArrayList;
import java.util.List;

public record StrictPeriodCloseBatchRequiredSourceRule(String message) implements StrictPeriodCloseBatchRule {
    @Override
    public List<String> check(StrictPeriodCloseBatch item) {
        if ("".equals(item.getSource().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
