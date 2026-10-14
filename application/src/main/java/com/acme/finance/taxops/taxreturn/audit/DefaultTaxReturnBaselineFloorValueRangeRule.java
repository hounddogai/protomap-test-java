package com.acme.finance.taxops.taxreturn.audit;

import java.util.ArrayList;
import java.util.List;

public record DefaultTaxReturnBaselineFloorValueRangeRule(
        double min,
        double max) implements DefaultTaxReturnBaselineRule {
    @Override
    public List<String> check(DefaultTaxReturnBaseline item) {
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
