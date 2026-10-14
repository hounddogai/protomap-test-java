package com.acme.finance.fpna.planversion.versionallocation;

import java.util.ArrayList;
import java.util.List;

public record FallbackPlanVersionAllocationLabelLengthRule(int maxLength) implements FallbackPlanVersionAllocationRule {
    @Override
    public List<String> check(FallbackPlanVersionAllocation item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
