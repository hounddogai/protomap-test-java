package com.acme.finance.leasing.renewal.variance;

import java.util.ArrayList;
import java.util.List;

public record LenientRenewalVarianceWeightRangeRule(double min, double max) implements LenientRenewalVarianceRule {
    @Override
    public List<String> check(LenientRenewalVariance item) {
        double value = item.getWeight();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("weight %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("weight %s is above %s", value, max));
        }
        return problems;
    }
}
