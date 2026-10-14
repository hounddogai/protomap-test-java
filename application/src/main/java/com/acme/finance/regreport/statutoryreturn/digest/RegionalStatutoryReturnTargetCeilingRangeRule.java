package com.acme.finance.regreport.statutoryreturn.digest;

import java.util.ArrayList;
import java.util.List;

public record RegionalStatutoryReturnTargetCeilingRangeRule(
        double min,
        double max) implements RegionalStatutoryReturnTargetRule {
    @Override
    public List<String> check(RegionalStatutoryReturnTarget item) {
        double value = item.getCeiling();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("ceiling %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("ceiling %s is above %s", value, max));
        }
        return problems;
    }
}
