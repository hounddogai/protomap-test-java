package com.acme.finance.fpna.planversion.versionallocation;

import java.util.ArrayList;
import java.util.List;

public record TieredPlanVersionNoticeExpiresAtRangeRule(int min, int max) implements TieredPlanVersionNoticeRule {
    @Override
    public List<String> check(TieredPlanVersionNotice item) {
        int value = item.getExpiresAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("expires at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
