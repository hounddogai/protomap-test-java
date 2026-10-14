package com.acme.finance.credit.exposure.variance;

import java.util.ArrayList;
import java.util.List;

public record ExposureVarianceRatioRangeRule(double min, double max) implements ExposureVarianceRule {
    @Override
    public List<String> check(ExposureVariance item) {
        double value = item.getRatio();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("ratio %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("ratio %s is above %s", value, max));
        }
        return problems;
    }
}
