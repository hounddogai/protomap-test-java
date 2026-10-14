package com.acme.finance.credit.limitbreach.milestone;

import java.util.ArrayList;
import java.util.List;

public record PrimaryLimitBreachCheckpointTaxRateRangeRule(
        double min,
        double max) implements PrimaryLimitBreachCheckpointRule {
    @Override
    public List<String> check(PrimaryLimitBreachCheckpoint item) {
        double value = item.getTaxRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("tax rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
