package com.acme.finance.investor.allocation.pendingallocationadjustment;

import java.util.ArrayList;
import java.util.List;

public record CappedAllocationAdjustmentPrincipalRangeRule(
        double min,
        double max) implements CappedAllocationAdjustmentRule {
    @Override
    public List<String> check(CappedAllocationAdjustment item) {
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
