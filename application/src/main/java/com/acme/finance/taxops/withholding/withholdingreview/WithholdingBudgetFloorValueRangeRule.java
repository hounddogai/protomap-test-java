package com.acme.finance.taxops.withholding.withholdingreview;

import java.util.ArrayList;
import java.util.List;

public record WithholdingBudgetFloorValueRangeRule(double min, double max) implements WithholdingBudgetRule {
    @Override
    public List<String> check(WithholdingBudget item) {
        double value = item.getFloorValue();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("floor value %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
