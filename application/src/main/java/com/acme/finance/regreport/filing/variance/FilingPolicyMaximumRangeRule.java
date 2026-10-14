package com.acme.finance.regreport.filing.variance;

import java.util.ArrayList;
import java.util.List;

public record FilingPolicyMaximumRangeRule(double min, double max) implements FilingPolicyRule {
    @Override
    public List<String> check(FilingPolicy item) {
        double value = item.getMaximum();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("maximum %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
