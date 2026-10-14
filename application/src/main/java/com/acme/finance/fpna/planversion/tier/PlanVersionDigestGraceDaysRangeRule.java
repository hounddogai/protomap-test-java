package com.acme.finance.fpna.planversion.tier;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionDigestGraceDaysRangeRule(int min, int max) implements PlanVersionDigestRule {
    @Override
    public List<String> check(PlanVersionDigest item) {
        int value = item.getGraceDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("grace days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
