package com.acme.finance.regreport.filing.window;

import java.util.ArrayList;
import java.util.List;

public record ManualFilingWindowRateRangeRule(double min, double max) implements ManualFilingWindowRule {
    @Override
    public List<String> check(ManualFilingWindow item) {
        double value = item.getRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
