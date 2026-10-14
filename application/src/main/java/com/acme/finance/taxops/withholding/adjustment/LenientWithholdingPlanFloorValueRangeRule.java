package com.acme.finance.taxops.withholding.adjustment;

import java.util.ArrayList;
import java.util.List;

public record LenientWithholdingPlanFloorValueRangeRule(double min, double max) implements LenientWithholdingPlanRule {
    @Override
    public List<String> check(LenientWithholdingPlan item) {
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
