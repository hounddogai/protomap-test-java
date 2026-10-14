package com.acme.finance.cashmgmt.cashposition.draft;

import java.util.ArrayList;
import java.util.List;

public record LenientCashPositionRuleAmountRangeRule(double min, double max) implements LenientCashPositionRuleRule {
    @Override
    public List<String> check(LenientCashPositionRule item) {
        double value = item.getAmount();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("amount %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
