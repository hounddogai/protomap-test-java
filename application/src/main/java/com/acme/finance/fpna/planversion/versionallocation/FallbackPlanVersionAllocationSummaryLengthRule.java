package com.acme.finance.fpna.planversion.versionallocation;

import java.util.ArrayList;
import java.util.List;

public record FallbackPlanVersionAllocationSummaryLengthRule(
        int maxLength) implements FallbackPlanVersionAllocationRule {
    @Override
    public List<String> check(FallbackPlanVersionAllocation item) {
        int size = item.getSummary().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("summary is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
