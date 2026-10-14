package com.acme.finance.credit.exposure.variance;

import java.util.ArrayList;
import java.util.List;

public record ExposureVarianceDurationMinutesRangeRule(int min, int max) implements ExposureVarianceRule {
    @Override
    public List<String> check(ExposureVariance item) {
        int value = item.getDurationMinutes();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("duration minutes %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("duration minutes %s is above %s", value, max));
        }
        return problems;
    }
}
