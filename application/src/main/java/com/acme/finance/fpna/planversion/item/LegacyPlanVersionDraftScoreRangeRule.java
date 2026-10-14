package com.acme.finance.fpna.planversion.item;

import java.util.ArrayList;
import java.util.List;

public record LegacyPlanVersionDraftScoreRangeRule(double min, double max) implements LegacyPlanVersionDraftRule {
    @Override
    public List<String> check(LegacyPlanVersionDraft item) {
        double value = item.getScore();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("score %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("score %s is above %s", value, max));
        }
        return problems;
    }
}
