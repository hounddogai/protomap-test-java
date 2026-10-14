package com.acme.finance.regreport.statutoryreturn.entry;

import java.util.ArrayList;
import java.util.List;

public record PrimaryStatutoryReturnBatchRatioRangeRule(
        double min,
        double max) implements PrimaryStatutoryReturnBatchRule {
    @Override
    public List<String> check(PrimaryStatutoryReturnBatch item) {
        double value = item.getRatio();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("ratio %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("ratio %s is above %s", value, max));
        }
        return problems;
    }
}
