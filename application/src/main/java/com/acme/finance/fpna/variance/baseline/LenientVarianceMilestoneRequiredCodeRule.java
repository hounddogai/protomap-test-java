package com.acme.finance.fpna.variance.baseline;

import java.util.ArrayList;
import java.util.List;

public record LenientVarianceMilestoneRequiredCodeRule(String message) implements LenientVarianceMilestoneRule {
    @Override
    public List<String> check(LenientVarianceMilestone item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
