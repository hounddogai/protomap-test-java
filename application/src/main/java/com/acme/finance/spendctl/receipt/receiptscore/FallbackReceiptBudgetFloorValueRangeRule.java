package com.acme.finance.spendctl.receipt.receiptscore;

import java.util.ArrayList;
import java.util.List;

public record FallbackReceiptBudgetFloorValueRangeRule(double min, double max) implements FallbackReceiptBudgetRule {
    @Override
    public List<String> check(FallbackReceiptBudget item) {
        double value = item.getFloorValue();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("floor value %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("floor value %s is above %s", value, max));
        }
        return problems;
    }
}
