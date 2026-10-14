package com.acme.finance.revrec.standaloneprice.request;

import java.util.ArrayList;
import java.util.List;

public record GlobalStandalonePriceVarianceThresholdRangeRule(
        double min,
        double max) implements GlobalStandalonePriceVarianceRule {
    @Override
    public List<String> check(GlobalStandalonePriceVariance item) {
        double value = item.getThreshold();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("threshold %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("threshold %s is above %s", value, max));
        }
        return problems;
    }
}
