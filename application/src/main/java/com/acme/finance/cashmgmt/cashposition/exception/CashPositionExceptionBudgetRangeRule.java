package com.acme.finance.cashmgmt.cashposition.exception;

import java.util.ArrayList;
import java.util.List;

public record CashPositionExceptionBudgetRangeRule(double min, double max) implements CashPositionExceptionRule {
    @Override
    public List<String> check(CashPositionException item) {
        double value = item.getBudget();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("budget %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
