package com.acme.finance.fpna.planversion.allocation;

import java.util.ArrayList;
import java.util.List;

public record PendingPlanVersionItemUpdatedAtRangeRule(int min, int max) implements PendingPlanVersionItemRule {
    @Override
    public List<String> check(PendingPlanVersionItem item) {
        int value = item.getUpdatedAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("updated at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
