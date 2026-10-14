package com.acme.finance.spendctl.policybreach.adjustment;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachQuotaRevisionRangeRule(int min, int max) implements PolicyBreachQuotaRule {
    @Override
    public List<String> check(PolicyBreachQuota item) {
        int value = item.getRevision();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("revision %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("revision %s is above %s", value, max));
        }
        return problems;
    }
}
