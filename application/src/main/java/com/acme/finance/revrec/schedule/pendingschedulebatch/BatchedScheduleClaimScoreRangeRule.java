package com.acme.finance.revrec.schedule.pendingschedulebatch;

import java.util.ArrayList;
import java.util.List;

public record BatchedScheduleClaimScoreRangeRule(double min, double max) implements BatchedScheduleClaimRule {
    @Override
    public List<String> check(BatchedScheduleClaim item) {
        double value = item.getScore();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("score %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
