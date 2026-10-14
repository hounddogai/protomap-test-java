package com.acme.finance.cashmgmt.sweep.segment;

import java.util.ArrayList;
import java.util.List;

public record SweepSummaryRequiredCurrencyRule(String message) implements SweepSummaryRule {
    @Override
    public List<String> check(SweepSummary item) {
        if ("".equals(item.getCurrency().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
