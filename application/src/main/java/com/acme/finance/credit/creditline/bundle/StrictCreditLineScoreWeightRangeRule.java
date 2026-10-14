package com.acme.finance.credit.creditline.bundle;

import java.util.ArrayList;
import java.util.List;

public record StrictCreditLineScoreWeightRangeRule(double min, double max) implements StrictCreditLineScoreRule {
    @Override
    public List<String> check(StrictCreditLineScore item) {
        double value = item.getWeight();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("weight %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
