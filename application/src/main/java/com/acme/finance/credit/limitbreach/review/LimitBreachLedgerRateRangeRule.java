package com.acme.finance.credit.limitbreach.review;

import java.util.ArrayList;
import java.util.List;

public record LimitBreachLedgerRateRangeRule(double min, double max) implements LimitBreachLedgerRule {
    @Override
    public List<String> check(LimitBreachLedger item) {
        double value = item.getRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
