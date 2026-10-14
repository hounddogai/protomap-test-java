package com.acme.finance.fpna.allocation.window;

import java.util.ArrayList;
import java.util.List;

public record AllocationAuditWeightRangeRule(double min, double max) implements AllocationAuditRule {
    @Override
    public List<String> check(AllocationAudit item) {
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
