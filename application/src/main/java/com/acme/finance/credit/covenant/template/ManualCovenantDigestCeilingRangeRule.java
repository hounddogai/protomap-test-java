package com.acme.finance.credit.covenant.template;

import java.util.ArrayList;
import java.util.List;

public record ManualCovenantDigestCeilingRangeRule(double min, double max) implements ManualCovenantDigestRule {
    @Override
    public List<String> check(ManualCovenantDigest item) {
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
