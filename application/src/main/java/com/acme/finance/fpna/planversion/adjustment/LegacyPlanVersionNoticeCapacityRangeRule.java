package com.acme.finance.fpna.planversion.adjustment;

import java.util.ArrayList;
import java.util.List;

public record LegacyPlanVersionNoticeCapacityRangeRule(int min, int max) implements LegacyPlanVersionNoticeRule {
    @Override
    public List<String> check(LegacyPlanVersionNotice item) {
        int value = item.getCapacity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("capacity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
