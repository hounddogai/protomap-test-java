package com.acme.finance.regreport.submission.budget;

import java.util.ArrayList;
import java.util.List;

public record SubmissionTierScoreRangeRule(double min, double max) implements SubmissionTierRule {
    @Override
    public List<String> check(SubmissionTier item) {
        double value = item.getScore();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("score %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
