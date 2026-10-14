package com.acme.finance.regreport.validation.reservation;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveValidationRollupMaximumRangeRule(double min, double max) implements AdaptiveValidationRollupRule {
    @Override
    public List<String> check(AdaptiveValidationRollup item) {
        double value = item.getMaximum();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("maximum %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
