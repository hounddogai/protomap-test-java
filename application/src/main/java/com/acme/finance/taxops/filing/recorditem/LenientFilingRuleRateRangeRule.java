package com.acme.finance.taxops.filing.recorditem;

import java.util.ArrayList;
import java.util.List;

public record LenientFilingRuleRateRangeRule(double min, double max) implements LenientFilingRuleRule {
    @Override
    public List<String> check(LenientFilingRule item) {
        double value = item.getRate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("rate %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("rate %s is above %s", value, max));
        }
        return problems;
    }
}
