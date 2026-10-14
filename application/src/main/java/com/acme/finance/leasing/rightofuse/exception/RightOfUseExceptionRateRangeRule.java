package com.acme.finance.leasing.rightofuse.exception;

import java.util.ArrayList;
import java.util.List;

public record RightOfUseExceptionRateRangeRule(double min, double max) implements RightOfUseExceptionRule {
    @Override
    public List<String> check(RightOfUseException item) {
        double value = item.getRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
