package com.acme.finance.investor.nav.proposal;

import java.util.ArrayList;
import java.util.List;

public record NavRecordCeilingRangeRule(double min, double max) implements NavRecordRule {
    @Override
    public List<String> check(NavRecord item) {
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
