package com.acme.finance.credit.covenant.metric;

import java.util.ArrayList;
import java.util.List;

public record CovenantRulePrincipalRangeRule(double min, double max) implements CovenantRuleRule {
    @Override
    public List<String> check(CovenantRule item) {
        double value = item.getPrincipal();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("principal %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("principal %s is above %s", value, max));
        }
        return problems;
    }
}
