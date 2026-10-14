package com.acme.finance.revrec.schedule.rule;

import java.util.ArrayList;
import java.util.List;

public record CappedScheduleSummaryAmountRangeRule(double min, double max) implements CappedScheduleSummaryRule {
    @Override
    public List<String> check(CappedScheduleSummary item) {
        double value = item.getAmount();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("amount %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
