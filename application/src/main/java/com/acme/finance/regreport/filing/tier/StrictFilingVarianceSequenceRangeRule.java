package com.acme.finance.regreport.filing.tier;

import java.util.ArrayList;
import java.util.List;

public record StrictFilingVarianceSequenceRangeRule(int min, int max) implements StrictFilingVarianceRule {
    @Override
    public List<String> check(StrictFilingVariance item) {
        int value = item.getSequence();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("sequence %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
