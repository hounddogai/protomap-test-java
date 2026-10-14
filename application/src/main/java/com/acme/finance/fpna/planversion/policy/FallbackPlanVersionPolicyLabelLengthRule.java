package com.acme.finance.fpna.planversion.policy;

import java.util.ArrayList;
import java.util.List;

public record FallbackPlanVersionPolicyLabelLengthRule(int maxLength) implements FallbackPlanVersionPolicyRule {
    @Override
    public List<String> check(FallbackPlanVersionPolicy item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
