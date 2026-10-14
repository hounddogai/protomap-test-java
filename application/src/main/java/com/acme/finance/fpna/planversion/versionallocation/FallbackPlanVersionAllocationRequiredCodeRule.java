package com.acme.finance.fpna.planversion.versionallocation;

import java.util.ArrayList;
import java.util.List;

public record FallbackPlanVersionAllocationRequiredCodeRule(
        String message) implements FallbackPlanVersionAllocationRule {
    @Override
    public List<String> check(FallbackPlanVersionAllocation item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
