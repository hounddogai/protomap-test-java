package com.acme.finance.leasing.lease.leaseplan;

import java.util.ArrayList;
import java.util.List;

public record RegionalLeasePlanRevisionRangeRule(int min, int max) implements RegionalLeasePlanRule {
    @Override
    public List<String> check(RegionalLeasePlan item) {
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
