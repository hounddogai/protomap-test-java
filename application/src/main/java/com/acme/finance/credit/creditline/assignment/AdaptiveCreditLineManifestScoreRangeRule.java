package com.acme.finance.credit.creditline.assignment;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveCreditLineManifestScoreRangeRule(
        double min,
        double max) implements AdaptiveCreditLineManifestRule {
    @Override
    public List<String> check(AdaptiveCreditLineManifest item) {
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
