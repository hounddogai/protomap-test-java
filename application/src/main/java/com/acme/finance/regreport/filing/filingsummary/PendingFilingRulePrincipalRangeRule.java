package com.acme.finance.regreport.filing.filingsummary;

import java.util.ArrayList;
import java.util.List;

public record PendingFilingRulePrincipalRangeRule(double min, double max) implements PendingFilingRuleRule {
    @Override
    public List<String> check(PendingFilingRule item) {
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
