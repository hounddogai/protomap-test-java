package com.acme.finance.fpna.planversion.versionallocation;

import java.util.ArrayList;
import java.util.List;

public record FallbackPlanVersionAllocationVersionRangeRule(
        int min,
        int max) implements FallbackPlanVersionAllocationRule {
    @Override
    public List<String> check(FallbackPlanVersionAllocation item) {
        int value = item.getVersion();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("version %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("version %s is above %s", value, max));
        }
        return problems;
    }
}
