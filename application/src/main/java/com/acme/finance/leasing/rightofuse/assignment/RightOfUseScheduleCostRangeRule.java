package com.acme.finance.leasing.rightofuse.assignment;

import java.util.ArrayList;
import java.util.List;

public record RightOfUseScheduleCostRangeRule(double min, double max) implements RightOfUseScheduleRule {
    @Override
    public List<String> check(RightOfUseSchedule item) {
        double value = item.getCost();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("cost %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
