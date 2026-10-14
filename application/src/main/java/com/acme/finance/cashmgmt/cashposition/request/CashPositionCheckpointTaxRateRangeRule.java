package com.acme.finance.cashmgmt.cashposition.request;

import java.util.ArrayList;
import java.util.List;

public record CashPositionCheckpointTaxRateRangeRule(double min, double max) implements CashPositionCheckpointRule {
    @Override
    public List<String> check(CashPositionCheckpoint item) {
        double value = item.getTaxRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("tax rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
