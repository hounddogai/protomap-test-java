package com.acme.finance.closeops.periodclose.digest;

import java.util.ArrayList;
import java.util.List;

public record PeriodCloseDigestWeightRangeRule(double min, double max) implements PeriodCloseDigestRule {
    @Override
    public List<String> check(PeriodCloseDigest item) {
        double value = item.getWeight();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("weight %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
