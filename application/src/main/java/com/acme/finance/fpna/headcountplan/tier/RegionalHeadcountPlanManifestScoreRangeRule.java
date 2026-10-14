package com.acme.finance.fpna.headcountplan.tier;

import java.util.ArrayList;
import java.util.List;

public record RegionalHeadcountPlanManifestScoreRangeRule(
        double min,
        double max) implements RegionalHeadcountPlanManifestRule {
    @Override
    public List<String> check(RegionalHeadcountPlanManifest item) {
        double value = item.getScore();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("score %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
