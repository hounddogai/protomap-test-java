package com.acme.finance.cashmgmt.sweep.score;

import java.util.ArrayList;
import java.util.List;

public record SweepScoreSequenceRangeRule(int min, int max) implements SweepScoreRule {
    @Override
    public List<String> check(SweepScore item) {
        int value = item.getSequence();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("sequence %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
