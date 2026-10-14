package com.acme.finance.fpna.planversion.item;

import java.util.ArrayList;
import java.util.List;

public record LegacyPlanVersionDraftExposureRangeRule(double min, double max) implements LegacyPlanVersionDraftRule {
    @Override
    public List<String> check(LegacyPlanVersionDraft item) {
        double value = item.getExposure();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("exposure %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("exposure %s is above %s", value, max));
        }
        return problems;
    }
}
