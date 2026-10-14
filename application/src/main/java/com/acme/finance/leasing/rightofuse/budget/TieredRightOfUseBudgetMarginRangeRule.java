package com.acme.finance.leasing.rightofuse.budget;

import java.util.ArrayList;
import java.util.List;

public record TieredRightOfUseBudgetMarginRangeRule(double min, double max) implements TieredRightOfUseBudgetRule {
    @Override
    public List<String> check(TieredRightOfUseBudget item) {
        double value = item.getMargin();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("margin %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
