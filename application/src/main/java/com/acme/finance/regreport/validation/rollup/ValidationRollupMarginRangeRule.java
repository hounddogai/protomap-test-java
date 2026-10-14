package com.acme.finance.regreport.validation.rollup;

import java.util.ArrayList;
import java.util.List;

public record ValidationRollupMarginRangeRule(double min, double max) implements ValidationRollupRule {
    @Override
    public List<String> check(ValidationRollup item) {
        double value = item.getMargin();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("margin %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
