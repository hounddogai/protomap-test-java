package com.acme.finance.leasing.lease.rollup;

import java.util.ArrayList;
import java.util.List;

public record LeaseTargetPrincipalRangeRule(double min, double max) implements LeaseTargetRule {
    @Override
    public List<String> check(LeaseTarget item) {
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
