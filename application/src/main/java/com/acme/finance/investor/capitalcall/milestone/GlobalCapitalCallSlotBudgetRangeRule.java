package com.acme.finance.investor.capitalcall.milestone;

import java.util.ArrayList;
import java.util.List;

public record GlobalCapitalCallSlotBudgetRangeRule(double min, double max) implements GlobalCapitalCallSlotRule {
    @Override
    public List<String> check(GlobalCapitalCallSlot item) {
        double value = item.getBudget();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("budget %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
