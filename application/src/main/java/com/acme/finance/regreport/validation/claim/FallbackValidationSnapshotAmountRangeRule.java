package com.acme.finance.regreport.validation.claim;

import java.util.ArrayList;
import java.util.List;

public record FallbackValidationSnapshotAmountRangeRule(
        double min,
        double max) implements FallbackValidationSnapshotRule {
    @Override
    public List<String> check(FallbackValidationSnapshot item) {
        double value = item.getAmount();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("amount %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("amount %s is above %s", value, max));
        }
        return problems;
    }
}
