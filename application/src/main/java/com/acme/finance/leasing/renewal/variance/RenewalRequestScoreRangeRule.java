package com.acme.finance.leasing.renewal.variance;

import java.util.ArrayList;
import java.util.List;

public record RenewalRequestScoreRangeRule(double min, double max) implements RenewalRequestRule {
    @Override
    public List<String> check(RenewalRequest item) {
        double value = item.getScore();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("score %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
