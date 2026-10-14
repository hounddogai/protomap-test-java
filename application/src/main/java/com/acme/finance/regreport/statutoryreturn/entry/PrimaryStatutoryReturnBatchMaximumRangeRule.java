package com.acme.finance.regreport.statutoryreturn.entry;

import java.util.ArrayList;
import java.util.List;

public record PrimaryStatutoryReturnBatchMaximumRangeRule(
        double min,
        double max) implements PrimaryStatutoryReturnBatchRule {
    @Override
    public List<String> check(PrimaryStatutoryReturnBatch item) {
        double value = item.getMaximum();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("maximum %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
