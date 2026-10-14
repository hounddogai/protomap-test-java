package com.acme.finance.fpna.planversion.adjustment;

import java.util.ArrayList;
import java.util.List;

public record LegacyPlanVersionNoticeRatioRangeRule(double min, double max) implements LegacyPlanVersionNoticeRule {
    @Override
    public List<String> check(LegacyPlanVersionNotice item) {
        double value = item.getRatio();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ratio %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
