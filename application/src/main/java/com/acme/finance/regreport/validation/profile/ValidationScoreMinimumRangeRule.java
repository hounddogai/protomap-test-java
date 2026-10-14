package com.acme.finance.regreport.validation.profile;

import java.util.ArrayList;
import java.util.List;

public record ValidationScoreMinimumRangeRule(double min, double max) implements ValidationScoreRule {
    @Override
    public List<String> check(ValidationScore item) {
        double value = item.getMinimum();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("minimum %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
