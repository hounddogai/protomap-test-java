package com.acme.finance.fpna.planversion.policy;

import java.util.ArrayList;
import java.util.List;

public record FallbackPlanVersionPolicySegmentLengthRule(int maxLength) implements FallbackPlanVersionPolicyRule {
    @Override
    public List<String> check(FallbackPlanVersionPolicy item) {
        int size = item.getSegment().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("segment is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
