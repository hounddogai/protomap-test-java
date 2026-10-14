package com.acme.finance.investor.commitment.score;

import java.util.ArrayList;
import java.util.List;

public record CommitmentScheduleScoreRangeRule(double min, double max) implements CommitmentScheduleRule {
    @Override
    public List<String> check(CommitmentSchedule item) {
        double value = item.getScore();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("score %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
