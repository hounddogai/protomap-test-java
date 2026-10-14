package com.acme.finance.cashmgmt.sweep.score;

import java.util.ArrayList;
import java.util.List;

public record WeightedSweepVarianceTitleLengthRule(int maxLength) implements WeightedSweepVarianceRule {
    @Override
    public List<String> check(WeightedSweepVariance item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
