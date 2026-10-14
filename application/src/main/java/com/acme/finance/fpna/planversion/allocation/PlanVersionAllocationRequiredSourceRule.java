package com.acme.finance.fpna.planversion.allocation;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionAllocationRequiredSourceRule(String message) implements PlanVersionAllocationRule {
    @Override
    public List<String> check(PlanVersionAllocation item) {
        if ("".equals(item.getSource().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
