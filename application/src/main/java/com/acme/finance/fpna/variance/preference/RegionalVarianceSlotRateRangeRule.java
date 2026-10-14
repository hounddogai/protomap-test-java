package com.acme.finance.fpna.variance.preference;

import java.util.ArrayList;
import java.util.List;

public record RegionalVarianceSlotRateRangeRule(double min, double max) implements RegionalVarianceSlotRule {
    @Override
    public List<String> check(RegionalVarianceSlot item) {
        double value = item.getRate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("rate %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("rate %s is above %s", value, max));
        }
        return problems;
    }
}
