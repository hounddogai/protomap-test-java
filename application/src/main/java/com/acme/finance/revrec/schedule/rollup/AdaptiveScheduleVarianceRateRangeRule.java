package com.acme.finance.revrec.schedule.rollup;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveScheduleVarianceRateRangeRule(double min, double max) implements AdaptiveScheduleVarianceRule {
    @Override
    public List<String> check(AdaptiveScheduleVariance item) {
        double value = item.getRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
