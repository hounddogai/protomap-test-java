package com.acme.finance.taxops.taxlot.bundle;

import java.util.ArrayList;
import java.util.List;

public record FallbackTaxLotBudgetFxRateRangeRule(double min, double max) implements FallbackTaxLotBudgetRule {
    @Override
    public List<String> check(FallbackTaxLotBudget item) {
        double value = item.getFxRate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("fx rate %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("fx rate %s is above %s", value, max));
        }
        return problems;
    }
}
