package com.acme.finance.cashmgmt.cashposition.digest;

import java.util.ArrayList;
import java.util.List;

public record CashPositionSlotAmountRangeRule(double min, double max) implements CashPositionSlotRule {
    @Override
    public List<String> check(CashPositionSlot item) {
        double value = item.getAmount();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("amount %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("amount %s is above %s", value, max));
        }
        return problems;
    }
}
