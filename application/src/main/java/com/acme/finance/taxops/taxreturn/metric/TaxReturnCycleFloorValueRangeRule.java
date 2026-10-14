package com.acme.finance.taxops.taxreturn.metric;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnCycleFloorValueRangeRule(double min, double max) implements TaxReturnCycleRule {
    @Override
    public List<String> check(TaxReturnCycle item) {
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
