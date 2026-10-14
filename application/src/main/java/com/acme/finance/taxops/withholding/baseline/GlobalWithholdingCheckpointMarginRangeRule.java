package com.acme.finance.taxops.withholding.baseline;

import java.util.ArrayList;
import java.util.List;

public record GlobalWithholdingCheckpointMarginRangeRule(
        double min,
        double max) implements GlobalWithholdingCheckpointRule {
    @Override
    public List<String> check(GlobalWithholdingCheckpoint item) {
        double value = item.getMargin();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("margin %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("margin %s is above %s", value, max));
        }
        return problems;
    }
}
