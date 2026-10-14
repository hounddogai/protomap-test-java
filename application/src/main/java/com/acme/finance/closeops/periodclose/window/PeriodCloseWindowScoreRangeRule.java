package com.acme.finance.closeops.periodclose.window;

import java.util.ArrayList;
import java.util.List;

public record PeriodCloseWindowScoreRangeRule(double min, double max) implements PeriodCloseWindowRule {
    @Override
    public List<String> check(PeriodCloseWindow item) {
        double value = item.getScore();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("score %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
