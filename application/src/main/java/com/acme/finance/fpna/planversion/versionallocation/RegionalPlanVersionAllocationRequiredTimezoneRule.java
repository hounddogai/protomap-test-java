package com.acme.finance.fpna.planversion.versionallocation;

import java.util.ArrayList;
import java.util.List;

public record RegionalPlanVersionAllocationRequiredTimezoneRule(
        String message) implements RegionalPlanVersionAllocationRule {
    @Override
    public List<String> check(RegionalPlanVersionAllocation item) {
        if ("".equals(item.getTimezone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
