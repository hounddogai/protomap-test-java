package com.acme.finance.fpna.headcountplan.planbundle;

import java.util.ArrayList;
import java.util.List;

public record PrimaryHeadcountPlanCheckpointScoreRangeRule(
        double min,
        double max) implements PrimaryHeadcountPlanCheckpointRule {
    @Override
    public List<String> check(PrimaryHeadcountPlanCheckpoint item) {
        double value = item.getScore();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("score %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
