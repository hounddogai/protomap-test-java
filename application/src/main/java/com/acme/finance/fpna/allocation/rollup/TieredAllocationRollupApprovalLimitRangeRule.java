package com.acme.finance.fpna.allocation.rollup;

import java.util.ArrayList;
import java.util.List;

public record TieredAllocationRollupApprovalLimitRangeRule(
        double min,
        double max) implements TieredAllocationRollupRule {
    @Override
    public List<String> check(TieredAllocationRollup item) {
        double value = item.getApprovalLimit();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("approval limit %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("approval limit %s is above %s", value, max));
        }
        return problems;
    }
}
