package com.acme.finance.closeops.accrual.notice;

import java.util.ArrayList;
import java.util.List;

public record AccrualWindowCostRangeRule(double min, double max) implements AccrualWindowRule {
    @Override
    public List<String> check(AccrualWindow item) {
        double value = item.getCost();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("cost %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
