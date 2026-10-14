package com.acme.finance.fpna.planversion.policy;

import java.util.ArrayList;
import java.util.List;

public record FallbackPlanVersionPolicyRequiredCodeRule(String message) implements FallbackPlanVersionPolicyRule {
    @Override
    public List<String> check(FallbackPlanVersionPolicy item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
