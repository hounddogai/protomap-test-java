package com.acme.finance.regreport.statutoryreturn.cycle;

import java.util.ArrayList;
import java.util.List;

public record StrictStatutoryReturnThresholdQuantityRangeRule(
        int min,
        int max) implements StrictStatutoryReturnThresholdRule {
    @Override
    public List<String> check(StrictStatutoryReturnThreshold item) {
        int value = item.getQuantity();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("quantity %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("quantity %s is above %s", value, max));
        }
        return problems;
    }
}
