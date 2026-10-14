package com.acme.finance.fpna.planversion.policy;

import java.util.ArrayList;
import java.util.List;

public record FallbackPlanVersionPolicyRequiredSegmentRule(String message) implements FallbackPlanVersionPolicyRule {
    @Override
    public List<String> check(FallbackPlanVersionPolicy item) {
        if ("".equals(item.getSegment().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
