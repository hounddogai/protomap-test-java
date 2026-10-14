package com.acme.finance.cashmgmt.cashposition.exception;

import java.util.ArrayList;
import java.util.List;

public record CashPositionExceptionDiscountRangeRule(double min, double max) implements CashPositionExceptionRule {
    @Override
    public List<String> check(CashPositionException item) {
        double value = item.getDiscount();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("discount %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
