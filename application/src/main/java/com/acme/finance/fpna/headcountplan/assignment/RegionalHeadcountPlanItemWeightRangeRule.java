package com.acme.finance.fpna.headcountplan.assignment;

import java.util.ArrayList;
import java.util.List;

public record RegionalHeadcountPlanItemWeightRangeRule(
        double min,
        double max) implements RegionalHeadcountPlanItemRule {
    @Override
    public List<String> check(RegionalHeadcountPlanItem item) {
        double value = item.getWeight();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("weight %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("weight %s is above %s", value, max));
        }
        return problems;
    }
}
