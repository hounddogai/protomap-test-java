package com.acme.finance.investor.capitalcall.estimate;

import java.util.ArrayList;
import java.util.List;

public record CapitalCallCheckpointFxRateRangeRule(double min, double max) implements CapitalCallCheckpointRule {
    @Override
    public List<String> check(CapitalCallCheckpoint item) {
        double value = item.getFxRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("fx rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
