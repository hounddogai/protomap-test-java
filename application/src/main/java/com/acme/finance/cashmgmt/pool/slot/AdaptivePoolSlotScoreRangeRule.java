package com.acme.finance.cashmgmt.pool.slot;

import java.util.ArrayList;
import java.util.List;

public record AdaptivePoolSlotScoreRangeRule(double min, double max) implements AdaptivePoolSlotRule {
    @Override
    public List<String> check(AdaptivePoolSlot item) {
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
