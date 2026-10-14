package com.acme.finance.investor.capitalcall.agreement;

import java.util.ArrayList;
import java.util.List;

public record CapitalCallWindowAmountRangeRule(double min, double max) implements CapitalCallWindowRule {
    @Override
    public List<String> check(CapitalCallWindow item) {
        double value = item.getAmount();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("amount %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
